package org.example.lowleveldesign.meetingscheduler.service;

import org.example.lowleveldesign.meetingscheduler.entity.ConflictDetector;
import org.example.lowleveldesign.meetingscheduler.entity.ConflictResolutionStrategy;
import org.example.lowleveldesign.meetingscheduler.entity.Slot;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

public class ConflictResolutionService {
    
    private final List<ConflictResolutionStrategy> strategies;
    
    public ConflictResolutionService() {
        this.strategies = new ArrayList<>();
        // Add default strategies
        strategies.add(new SuggestAlternativeTimeStrategy());
        strategies.add(new SuggestAlternativeRoomStrategy());
        strategies.add(new ExtendMeetingTimeStrategy());
    }
    
    /**
     * Attempts to resolve a booking conflict using available strategies
     * @param roomId The room where conflict occurred
     * @param requestedSlot The requested slot
     * @param conflictingSlots List of conflicting slots
     * @return ResolutionResult containing resolution attempt details
     */
    public ResolutionResult resolveConflict(UUID roomId, Slot requestedSlot, List<Slot> conflictingSlots) {
        // Sort strategies by priority
        strategies.sort(Comparator.comparingInt(ConflictResolutionStrategy::getPriority));
        
        for (ConflictResolutionStrategy strategy : strategies) {
            try {
                if (strategy.resolveConflict(roomId, requestedSlot, conflictingSlots)) {
                    return new ResolutionResult(true, strategy.getDescription(), null);
                }
            } catch (Exception e) {
                // Log the error but continue with next strategy
                System.err.println("Strategy " + strategy.getDescription() + " failed: " + e.getMessage());
            }
        }
        
        return new ResolutionResult(false, "No resolution strategy succeeded", null);
    }
    
    /**
     * Suggests alternative time slots based on available gaps
     * @param requestedSlot The originally requested slot
     * @param conflictingSlots List of conflicting slots
     * @return List of suggested alternative slots
     */
    public List<Slot> suggestAlternativeSlots(Slot requestedSlot, List<Slot> conflictingSlots) {
        List<Slot> suggestions = new ArrayList<>();
        
        // Sort conflicting slots by start time
        conflictingSlots.sort(Comparator.comparing(Slot::getStart));
        
        LocalDateTime currentTime = requestedSlot.getStart();
        long requestedDuration = ChronoUnit.MINUTES.between(requestedSlot.getStart(), requestedSlot.getEnd());
        
        for (Slot conflictingSlot : conflictingSlots) {
            // Check if there's enough time before this conflicting slot
            long availableTime = ChronoUnit.MINUTES.between(currentTime, conflictingSlot.getStart());
            if (availableTime >= requestedDuration + ConflictDetector.getMinimumBufferMinutes()) {
                LocalDateTime suggestedStart = currentTime;
                LocalDateTime suggestedEnd = suggestedStart.plus(requestedDuration, ChronoUnit.MINUTES);
                suggestions.add(new Slot(suggestedStart, suggestedEnd));
            }
            
            // Move current time to after this conflicting slot
            currentTime = conflictingSlot.getEnd().plus(ConflictDetector.getMinimumBufferMinutes(), ChronoUnit.MINUTES);
        }
        
        return suggestions;
    }
    
    /**
     * Result of a conflict resolution attempt
     */
    public static class ResolutionResult {
        private final boolean resolved;
        private final String description;
        private final List<Slot> alternativeSlots;
        
        public ResolutionResult(boolean resolved, String description, List<Slot> alternativeSlots) {
            this.resolved = resolved;
            this.description = description;
            this.alternativeSlots = alternativeSlots;
        }
        
        public boolean isResolved() {
            return resolved;
        }
        
        public String getDescription() {
            return description;
        }
        
        public List<Slot> getAlternativeSlots() {
            return alternativeSlots;
        }
    }
    
    /**
     * Strategy to suggest alternative time slots
     */
    private static class SuggestAlternativeTimeStrategy implements ConflictResolutionStrategy {
        @Override
        public boolean resolveConflict(UUID roomId, Slot requestedSlot, List<Slot> conflictingSlots) {
            // This strategy doesn't actually resolve the conflict,
            // but provides alternative suggestions
            return false;
        }
        
        @Override
        public int getPriority() {
            return 1;
        }
        
        @Override
        public String getDescription() {
            return "Suggest alternative time slots";
        }
    }
    
    /**
     * Strategy to suggest alternative rooms
     */
    private static class SuggestAlternativeRoomStrategy implements ConflictResolutionStrategy {
        @Override
        public boolean resolveConflict(UUID roomId, Slot requestedSlot, List<Slot> conflictingSlots) {
            // This would require access to other rooms
            return false;
        }
        
        @Override
        public int getPriority() {
            return 2;
        }
        
        @Override
        public String getDescription() {
            return "Suggest alternative rooms";
        }
    }
    
    /**
     * Strategy to extend meeting time if possible
     */
    private static class ExtendMeetingTimeStrategy implements ConflictResolutionStrategy {
        @Override
        public boolean resolveConflict(UUID roomId, Slot requestedSlot, List<Slot> conflictingSlots) {
            // Check if we can extend the meeting time to avoid conflicts
            // This is a simplified implementation
            return false;
        }
        
        @Override
        public int getPriority() {
            return 3;
        }
        
        @Override
        public String getDescription() {
            return "Extend meeting time if possible";
        }
    }
}
