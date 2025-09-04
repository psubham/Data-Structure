package org.example.lowleveldesign.lockerSystem;

import java.util.Collection;
import java.util.Optional;

public interface LockerAllocator {
    Optional<Locker> assign(Collection<Locker> lockers, LockerType need);
}
