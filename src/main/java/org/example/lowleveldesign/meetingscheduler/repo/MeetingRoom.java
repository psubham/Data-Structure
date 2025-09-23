package org.example.lowleveldesign.meetingscheduler.repo;

import org.example.lowleveldesign.meetingscheduler.entity.*;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantLock;

public class MeetingRoom implements IMeetingRoom {
    List<Slot> blockSlots;
    Integer capacity;
    Boolean isProjector;
    Boolean isTouchScreen;
    String name;
    UUID id;
    ReentrantLock lock = new ReentrantLock();
    public MeetingRoom(List<Slot> blockSlots, Integer capacity, Boolean isProjector, Boolean isTouchScreen, String name, UUID id) {
        this.blockSlots = blockSlots;
        this.capacity = capacity;
        this.isProjector = isProjector;
        this.isTouchScreen = isTouchScreen;
        this.name = name;
        this.id = id;
    }

    @Override
    public Boolean isAvailable(Slot bookingSlot) {
        // Validate the slot first
        if (!ConflictDetector.isValidSlot(bookingSlot)) {
            return false;
        }
        
        // Check for conflicts using the enhanced conflict detector
        List<Slot> conflicts = ConflictDetector.detectConflicts(bookingSlot, blockSlots);
        return conflicts.isEmpty();
    }

    /**
     * Enhanced availability check that returns conflict information
     * @param bookingSlot The slot to check
     * @return ConflictInfo containing availability status and conflict details
     */
    public ConflictInfo checkAvailabilityWithDetails(Slot bookingSlot) {
        if (!ConflictDetector.isValidSlot(bookingSlot)) {
            return new ConflictInfo(false, null, BookingConflictException.ConflictType.INVALID_TIME_SLOT);
        }
        
        List<Slot> conflicts = ConflictDetector.detectConflicts(bookingSlot, blockSlots);
        if (conflicts.isEmpty()) {
            return new ConflictInfo(true, null, null);
        }
        
        BookingConflictException.ConflictType conflictType = 
            ConflictDetector.determineConflictType(bookingSlot, conflicts);
        
        return new ConflictInfo(false, conflicts, conflictType);
    }

    // Legacy method for backward compatibility
    private boolean isOverlap(Slot slot1, Slot slot2){
        return ConflictDetector.isOverlap(slot1, slot2);
    }

    @Override
    public List<Slot> bookSlots() {
        return blockSlots;
    }

    @Override
    public Integer getCapacity() {
        return capacity;
    }

    @Override
    public Boolean isProjectorAvailable() {
        return isProjector;
    }

    @Override
    public Boolean isTouchBoarAvailable() {
        return isTouchScreen;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public UUID getId() {
        return id;
    }

    @Override
    public Boolean blockSlot(Slot bookingSlot) {
        lock.lock();
        try{
            blockSlots.add(bookingSlot);
        }finally {
            lock.unlock();
        }
        return true;
    }

    @Override
    public Boolean cancelSlot(Slot bookingSlot) {
        lock.lock();
        try{
            //todoo remove the slot.
           // blockSlots.remove(bookingSlot);
        }finally {
            lock.unlock();
        }
        return true;    }
}
