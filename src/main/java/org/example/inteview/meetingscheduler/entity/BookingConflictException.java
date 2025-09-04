package org.example.inteview.meetingscheduler.entity;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class BookingConflictException extends RuntimeException {
    private final UUID roomId;
    private final Slot requestedSlot;
    private final List<Slot> conflictingSlots;
    private final ConflictType conflictType;

    public enum ConflictType {
        EXACT_OVERLAP,
        PARTIAL_OVERLAP,
        ADJACENT_CONFLICT,
        INVALID_TIME_SLOT
    }

    public BookingConflictException(UUID roomId, Slot requestedSlot, List<Slot> conflictingSlots, ConflictType conflictType) {
        super(String.format("Booking conflict detected for room %s. Requested slot: %s to %s", 
            roomId, requestedSlot.getStart(), requestedSlot.getEnd()));
        this.roomId = roomId;
        this.requestedSlot = requestedSlot;
        this.conflictingSlots = conflictingSlots;
        this.conflictType = conflictType;
    }

    public BookingConflictException(UUID roomId, Slot requestedSlot, ConflictType conflictType) {
        this(roomId, requestedSlot, null, conflictType);
    }

    public UUID getRoomId() {
        return roomId;
    }

    public Slot getRequestedSlot() {
        return requestedSlot;
    }

    public List<Slot> getConflictingSlots() {
        return conflictingSlots;
    }

    public ConflictType getConflictType() {
        return conflictType;
    }

    @Override
    public String getMessage() {
        StringBuilder message = new StringBuilder();
        message.append("Booking conflict detected for room ").append(roomId).append("\n");
        message.append("Requested slot: ").append(requestedSlot.getStart()).append(" to ").append(requestedSlot.getEnd()).append("\n");
        message.append("Conflict type: ").append(conflictType).append("\n");
        
        if (conflictingSlots != null && !conflictingSlots.isEmpty()) {
            message.append("Conflicting slots:\n");
            for (Slot slot : conflictingSlots) {
                message.append("  - ").append(slot.getStart()).append(" to ").append(slot.getEnd()).append("\n");
            }
        }
        
        return message.toString();
    }
}
