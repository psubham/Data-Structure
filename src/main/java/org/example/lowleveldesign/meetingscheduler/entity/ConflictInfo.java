package org.example.lowleveldesign.meetingscheduler.entity;

import java.util.List;

public class ConflictInfo {
    private final boolean isAvailable;
    private final List<Slot> conflictingSlots;
    private final BookingConflictException.ConflictType conflictType;

    public ConflictInfo(boolean isAvailable, List<Slot> conflictingSlots, BookingConflictException.ConflictType conflictType) {
        this.isAvailable = isAvailable;
        this.conflictingSlots = conflictingSlots;
        this.conflictType = conflictType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public List<Slot> getConflictingSlots() {
        return conflictingSlots;
    }

    public BookingConflictException.ConflictType getConflictType() {
        return conflictType;
    }

    public boolean hasConflicts() {
        return !isAvailable && conflictingSlots != null && !conflictingSlots.isEmpty();
    }

    @Override
    public String toString() {
        if (isAvailable) {
            return "ConflictInfo{available=true}";
        } else {
            return String.format("ConflictInfo{available=false, conflictType=%s, conflicts=%d}", 
                conflictType, conflictingSlots != null ? conflictingSlots.size() : 0);
        }
    }
}
