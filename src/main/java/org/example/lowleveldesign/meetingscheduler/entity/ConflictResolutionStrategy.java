package org.example.lowleveldesign.meetingscheduler.entity;

import java.util.List;
import java.util.UUID;

public interface ConflictResolutionStrategy {
    
    /**
     * Attempts to resolve a booking conflict
     * @param roomId The room ID where conflict occurred
     * @param requestedSlot The slot that was requested
     * @param conflictingSlots List of slots that conflict with the request
     * @return true if conflict was resolved, false otherwise
     */
    boolean resolveConflict(UUID roomId, Slot requestedSlot, List<Slot> conflictingSlots);
    
    /**
     * Gets the priority of this resolution strategy (lower number = higher priority)
     * @return priority number
     */
    int getPriority();
    
    /**
     * Gets a description of what this strategy does
     * @return strategy description
     */
    String getDescription();
}
