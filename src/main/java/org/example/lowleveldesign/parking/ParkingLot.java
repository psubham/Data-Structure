package org.example.lowleveldesign.parking;


import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class ParkingLot {
    private final Map<String, SpotType> spots = new HashMap<>();
    private final Set<String> free = new HashSet<>();
    private final Map<String, Ticket> active = new ConcurrentHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();
    private final Clock clock;
    private final PricingPolicy policy;

    public ParkingLot(Clock clock, PricingPolicy policy) {
        this.clock = clock; this.policy = policy;
    }

    public void addSpot(String spotId, SpotType type) {
        lock.lock();
        try { spots.put(spotId, type); free.add(spotId); }
        finally { lock.unlock(); }
    }

    public Ticket enter(SpotType type) {
        lock.lock();
        try {
            String spotId = free.stream().filter(s -> spots.get(s) == type).findFirst()
                    .orElseThrow(() -> new IllegalStateException("No free spot for " + type));
            free.remove(spotId);
            Ticket t = new Ticket(spotId, type, clock.nowMillis());
            active.put(t.ticketId, t);
            return t;
        } finally { lock.unlock(); }
    }

    public Receipt exit(String ticketId, boolean lostTicket) {
        Ticket t = active.get(ticketId);
        if (t == null || t.state != TicketState.ACTIVE) throw new NoSuchElementException("ticket");
        t.exitMs = clock.nowMillis();
        t.state = TicketState.EXITED;
        lock.lock();
        try { free.add(t.spotId); } finally { lock.unlock(); }
        java.math.BigDecimal amount = policy.price(t, lostTicket);
        return new Receipt(t, amount, lostTicket);
    }

    public static class Receipt {
        public final String ticketId;
        public final String spotId;
        public final SpotType type;
        public final long entryMs, exitMs;
        public final java.math.BigDecimal amount;
        public final boolean lostTicket;
        Receipt(Ticket t, java.math.BigDecimal amount, boolean lost) {
            this.ticketId = t.ticketId; this.spotId = t.spotId; this.type = t.type;
            this.entryMs = t.entryMs; this.exitMs = t.exitMs;
            this.amount = amount; this.lostTicket = lost;
        }
        @Override public String toString() {
            return "Receipt{ticket=%s, spot=%s, type=%s, amount=%s, lost=%s}".formatted(
                    ticketId, spotId, type, amount, lostTicket
            );
        }
    }
}

