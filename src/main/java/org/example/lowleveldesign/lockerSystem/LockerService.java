package org.example.lowleveldesign.lockerSystem;

import java.security.SecureRandom;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class LockerService {
    private final Map<String, Locker> lockers = new ConcurrentHashMap<>();
    private final Map<String, LockerHold> holds = new ConcurrentHashMap<>();
    private final LockerAllocator allocator = new SmallestFitAllocator();
    private final SecureRandom rnd = new SecureRandom();

    public LockerService(List<Locker> inventory) {
        for (Locker l : inventory) lockers.put(l.id, l);
    }

    public LockerHold reserve(LockerType need, long ttlMs) {
        Locker locker = allocator.assign(lockers.values(), need)
                .orElseThrow(() -> new IllegalStateException("No locker available"));
        if (!locker.tryOccupy()) throw new IllegalStateException("Race: locker taken");

        String holdId = UUID.randomUUID().toString();
        String otp = String.format("%06d", rnd.nextInt(1_000_000));
        long exp = System.currentTimeMillis() + ttlMs;
        LockerHold hold = new LockerHold(holdId, locker.id, otp, exp);
        holds.put(holdId, hold);
        return hold;
    }

    public void open(String holdId, String otp) {
        LockerHold hold = holds.get(holdId);
        if (hold == null) throw new NoSuchElementException("hold not found");
        if (hold.completed) return; // idempotent
        if (hold.isExpired()) { releaseExpired(hold); throw new IllegalStateException("hold expired"); }
        if (!Objects.equals(hold.otp, otp)) throw new SecurityException("bad otp");
        hold.completed = true;
    }

    public void complete(String holdId) {
        LockerHold hold = holds.get(holdId);
        if (hold == null) return;
        Locker locker = lockers.get(hold.lockerId);
        locker.release();
        holds.remove(holdId);
    }

    public int sweepExpired() {
        int n = 0;
        for (LockerHold h : new ArrayList<>(holds.values())) {
            if (!h.completed && h.isExpired()) { releaseExpired(h); n++; }
        }
        return n;
    }

    private void releaseExpired(LockerHold hold) {
        Locker locker = lockers.get(hold.lockerId);
        locker.release();
        holds.remove(hold.holdId);
    }
}
