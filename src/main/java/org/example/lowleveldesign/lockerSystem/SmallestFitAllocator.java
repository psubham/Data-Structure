package org.example.lowleveldesign.lockerSystem;

import java.util.Collection;
import java.util.Comparator;
import java.util.Optional;

public class SmallestFitAllocator implements LockerAllocator{
    @Override
    public Optional<Locker> assign(Collection<Locker> lockers, LockerType need) {
        int needRank = need.ordinal();
        return lockers.stream()
                .filter(l -> !l.isOccupied() && l.size.ordinal() >= needRank)
                .sorted(Comparator.comparingInt(l -> l.size.ordinal()))
                .findFirst();
    }
}
