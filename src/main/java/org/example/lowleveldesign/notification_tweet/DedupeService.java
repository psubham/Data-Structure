package org.example.lowleveldesign.notification_tweet;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DedupeService {
    private final Map<String, Long> seen = new ConcurrentHashMap<>(); // key -> expiry
    private final long ttlMs;

    public DedupeService(long ttlMs) { this.ttlMs = ttlMs; }

    // returns true if this key is new; false if duplicate
    public boolean tryMark(String key) {
        long now = System.currentTimeMillis();
        seen.entrySet().removeIf(e -> e.getValue() < now); // lazy clean
        return seen.putIfAbsent(key, now + ttlMs) == null;
    }
}
