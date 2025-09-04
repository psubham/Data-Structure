package org.example.inteview.meetingscheduler.entity;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ConflictDetector {
    
    private static final int MINIMUM_BUFFER_MINUTES = 15; // Minimum buffer between meetings
    
    /**
     * Detects conflicts between a requested slot and existing booked slots
     * @param requestedSlot The slot being requested
     * @param bookedSlots List of already booked slots
     * @return List of conflicting slots, empty if no conflicts
     */
    public static List<Slot> detectConflicts(Slot requestedSlot, List<Slot> bookedSlots) {
        if (bookedSlots == null || bookedSlots.isEmpty()) {
            return new ArrayList<>();
        }
        
        return bookedSlots.stream()
                .filter(bookedSlot -> hasConflict(requestedSlot, bookedSlot))
                .collect(Collectors.toList());
    }
    
    /**
     * Checks if two slots have any conflict (overlap or buffer violation)
     * @param slot1 First slot
     * @param slot2 Second slot
     * @return true if there's a conflict
     */
    public static boolean hasConflict(Slot slot1, Slot slot2) {
        return isOverlap(slot1, slot2) || violatesBuffer(slot1, slot2);
    }
    
    /**
     * Checks if two slots overlap
     * @param slot1 First slot
     * @param slot2 Second slot
     * @return true if slots overlap
     */
    public static boolean isOverlap(Slot slot1, Slot slot2) {
        return slot1.getStart().isBefore(slot2.getEnd()) && 
               slot2.getStart().isBefore(slot1.getEnd());
    }
    
    /**
     * Checks if two slots violate the minimum buffer requirement
     * @param slot1 First slot
     * @param slot2 Second slot
     * @return true if buffer is violated
     */
    public static boolean violatesBuffer(Slot slot1, Slot slot2) {
        // Check if slots are too close to each other
        if (slot1.getEnd().isBefore(slot2.getStart())) {
            long minutesBetween = ChronoUnit.MINUTES.between(slot1.getEnd(), slot2.getStart());
            return minutesBetween < MINIMUM_BUFFER_MINUTES;
        } else if (slot2.getEnd().isBefore(slot1.getStart())) {
            long minutesBetween = ChronoUnit.MINUTES.between(slot2.getEnd(), slot1.getStart());
            return minutesBetween < MINIMUM_BUFFER_MINUTES;
        }
        return false;
    }
    
    /**
     * Determines the type of conflict between slots
     * @param requestedSlot The requested slot
     * @param conflictingSlots List of conflicting slots
     * @return ConflictType
     */
    public static BookingConflictException.ConflictType determineConflictType(Slot requestedSlot, List<Slot> conflictingSlots) {
        if (conflictingSlots.isEmpty()) {
            return null;
        }
        
        // Check for exact overlap
        boolean hasExactOverlap = conflictingSlots.stream()
                .anyMatch(conflicting -> isExactOverlap(requestedSlot, conflicting));
        if (hasExactOverlap) {
            return BookingConflictException.ConflictType.EXACT_OVERLAP;
        }
        
        // Check for partial overlap
        boolean hasPartialOverlap = conflictingSlots.stream()
                .anyMatch(conflicting -> isOverlap(requestedSlot, conflicting));
        if (hasPartialOverlap) {
            return BookingConflictException.ConflictType.PARTIAL_OVERLAP;
        }
        
        // Check for adjacent conflicts (buffer violations)
        boolean hasAdjacentConflict = conflictingSlots.stream()
                .anyMatch(conflicting -> violatesBuffer(requestedSlot, conflicting));
        if (hasAdjacentConflict) {
            return BookingConflictException.ConflictType.ADJACENT_CONFLICT;
        }
        
        return BookingConflictException.ConflictType.INVALID_TIME_SLOT;
    }
    
    /**
     * Checks if two slots have exact overlap (same start and end times)
     * @param slot1 First slot
     * @param slot2 Second slot
     * @return true if exact overlap
     */
    private static boolean isExactOverlap(Slot slot1, Slot slot2) {
        return slot1.getStart().equals(slot2.getStart()) && 
               slot1.getEnd().equals(slot2.getEnd());
    }
    
    /**
     * Validates if a slot is valid (start before end)
     * @param slot The slot to validate
     * @return true if valid
     */
    public static boolean isValidSlot(Slot slot) {
        return slot.getStart() != null && 
               slot.getEnd() != null && 
               slot.getStart().isBefore(slot.getEnd());
    }
    
    /**
     * Gets the minimum buffer time in minutes
     * @return buffer time in minutes
     */
    public static int getMinimumBufferMinutes() {
        return MINIMUM_BUFFER_MINUTES;
    }
}
