package org.example.lowleveldesign.notification_tweet;

import java.util.*;
import java.util.concurrent.*;

public class FanoutConsumer {
    // thresholds (tune for prod)
    private static final int BATCH_SIZE = 50;
    private static final long MAX_AGE_MS = 200;

    private static final class UserBuffer {
        long firstTs = System.currentTimeMillis();
        List<FanoutJob> jobs = new ArrayList<>(64);
    }

    private final Map<String, UserBuffer> buffers = new ConcurrentHashMap<>();
    private final ScheduledExecutorService flusher = Executors.newSingleThreadScheduledExecutor();

    private final RollupService rollup;
    private final DedupeService dedupe;
    private final InboxRepository inbox;

    public FanoutConsumer(RollupService rollup, DedupeService dedupe, InboxRepository inbox) {
        this.rollup = rollup; this.dedupe = dedupe; this.inbox = inbox;
        flusher.scheduleAtFixedRate(this::flushAged, 50, 50, TimeUnit.MILLISECONDS);
    }

    // In real app, annotate with @KafkaListener(topics="fanout.jobs")
    public void onMessage(FanoutJob job) {
        var buf = buffers.computeIfAbsent(job.receiverUserId, u -> new UserBuffer());
        synchronized (buf) {
            buf.jobs.add(job);
            if (buf.jobs.size() >= BATCH_SIZE) {
                flush(job.receiverUserId, buf);
            }
        }
    }

    private void flushAged() {
        long now = System.currentTimeMillis();
        for (var e : buffers.entrySet()) {
            var buf = e.getValue();
            synchronized (buf) {
                if (!buf.jobs.isEmpty() && now - buf.firstTs >= MAX_AGE_MS) {
                    flush(e.getKey(), buf);
                }
            }
        }
    }

    private void flush(String userId, UserBuffer buf) {
        var jobs = new ArrayList<>(buf.jobs);
        buf.jobs.clear();
        buf.firstTs = System.currentTimeMillis();

        // Rollup multiple raw events into fewer notifications
        List<Notification> notifs = rollup.coalesce(userId, jobs);

        // Idempotency (at-least-once safe): skip already-seen event groups
        List<Notification> fresh = new ArrayList<>(notifs.size());
        for (var n : notifs) {
            String key = "dedupe:" + n.getEventKey();
            if (dedupe.tryMark(key)) fresh.add(n);
        }

        if (!fresh.isEmpty()) {
            inbox.bulkInsert(userId, fresh);
            // In real app: emit delivery.requested events for push/email workers
        }
    }
}
