package org.example.lowleveldesign.bookingSystem;

import java.util.BitSet;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class TripInventory {
    private final int seatCount;
    private final int segmentsCount;
    private final BitSet[] seatOcc;
    private final Map<String, Hold> holds = new ConcurrentHashMap<>();
    private final ReentrantLock lock = new ReentrantLock();

    TripInventory(int seatCount, int stopsCount) {
        this.seatCount = seatCount;
        this.segmentsCount = Math.max(0, stopsCount - 1);
        this.seatOcc = new BitSet[seatCount];
        for (int i = 0; i < seatCount; i++) seatOcc[i] = new BitSet(segmentsCount);
    }

    public Hold placeHold(int fromIdx, int toIdxExclusive, long ttlMs) {
        lock.lock();
        try {
            sweepExpiredHoldsUnsafe();

            int seat = findSeatUnsafe(fromIdx, toIdxExclusive);
            if (seat < 0) throw new IllegalStateException("No seat available");

            String holdId = UUID.randomUUID().toString();
            Hold h = new Hold(holdId, seat, fromIdx, toIdxExclusive, System.currentTimeMillis() + ttlMs);
            holds.put(holdId, h);
            return h;
        } finally { lock.unlock(); }
    }


    public void confirm(String holdId) {
        lock.lock();
        try {
            Hold h = getActiveHoldUnsafe(holdId);
            if (h.state == HoldState.BOOKED) return;   // idempotent
            if (h.expired()) { h.state = HoldState.CANCELED; holds.remove(holdId); throw new IllegalStateException("Hold expired"); }

            // Double-check seat still free vs confirmed occupancy
            BitSet occ = seatOcc[h.seatNo];
            if (occ.get(h.fromIdx, h.toIdx).cardinality() > 0) {
                // This should not happen if we check holds on selection, but re-check for safety
                h.state = HoldState.CANCELED; holds.remove(holdId);
                throw new IllegalStateException("Seat conflict on confirm");
            }

            occ.set(h.fromIdx, h.toIdx);
            h.state = HoldState.BOOKED;
            holds.remove(holdId);
        } finally { lock.unlock(); }
    }

    public void cancelHold(String holdId) {
        lock.lock();
        try {
            Hold h = holds.get(holdId);
            if (h != null && h.state == HoldState.HELD) {
                h.state = HoldState.CANCELED;
                holds.remove(holdId);
            }
        } finally { lock.unlock(); }
    }

    public int availableSeats(int fromIdx, int toIdxExclusive) {
        lock.lock();
        try {
            sweepExpiredHoldsUnsafe();
            int cnt = 0;
            for (int s = 0; s < seatCount; s++) {
                if (isSeatFreeConsideringHoldsUnsafe(s, fromIdx, toIdxExclusive)) cnt++;
            }
            return cnt;
        } finally { lock.unlock(); }
    }

    private int findSeatUnsafe(int fromIdx, int toIdx) {
        for (int s = 0; s < seatCount; s++) {
            if (isSeatFreeConsideringHoldsUnsafe(s, fromIdx, toIdx)) return s;
        }
        return -1;
    }

    private boolean isSeatFreeConsideringHoldsUnsafe(int seat, int fromIdx, int toIdx) {
        if (segmentsCount == 0) return true;
        // Check confirmed occupancy
        if (seatOcc[seat].get(fromIdx, toIdx).cardinality() > 0) return false;

        // Check active holds overlapping the seat
        for (Hold h : holds.values()) {
            if (h.state != HoldState.HELD || h.seatNo != seat || h.expired()) continue;
            if (overlap(fromIdx, toIdx, h.fromIdx, h.toIdx)) return false;
        }
        return true;
    }

    private boolean overlap(int aL, int aR, int bL, int bR) {
        // [aL,aR) overlaps [bL,bR) if aL < bR && bL < aR
        return aL < bR && bL < aR;
    }

    private Hold getActiveHoldUnsafe(String holdId) {
        Hold h = holds.get(holdId);
        if (h == null) throw new NoSuchElementException("Hold not found");
        return h;
    }

    private void sweepExpiredHoldsUnsafe() {
        holds.values().removeIf(h -> h.state == HoldState.HELD && h.expired());
    }
}
