package org.example.lowleveldesign.meetingscheduler.service;

import org.example.lowleveldesign.meetingscheduler.entity.BookingConflictException;
import org.example.lowleveldesign.meetingscheduler.entity.ConflictInfo;
import org.example.lowleveldesign.meetingscheduler.inf.MeetingScheduler;
import org.example.lowleveldesign.meetingscheduler.entity.MeetingDetails;
import org.example.lowleveldesign.meetingscheduler.repo.MeetingRoom;
import org.example.lowleveldesign.meetingscheduler.entity.Slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


public class MeetingRoomScheduler implements MeetingScheduler {
    List<MeetingRoom> meetingRoomList;
    HashMap<UUID, MeetingRoom> meetingRoomHashMap;

    public MeetingRoomScheduler() {
        this.meetingRoomList = new ArrayList<>();
        // Can be read from config
        MeetingRoom room1 = new MeetingRoom(new ArrayList<>(), 2, true,
                true, "test", UUID.randomUUID());
        meetingRoomList.add(room1);
        meetingRoomHashMap = new HashMap<>();
        meetingRoomHashMap.put(room1.getId(), room1);
    }

    @Override
    public MeetingDetails book(UUID meetingRoomId, Slot bookTime) {
        MeetingRoom room = meetingRoomHashMap.get(meetingRoomId);
        if (room == null) {
            throw new IllegalArgumentException("Meeting room not found: " + meetingRoomId);
        }
        
        // Check for conflicts with detailed information
        ConflictInfo conflictInfo = room.checkAvailabilityWithDetails(bookTime);
        if (!conflictInfo.isAvailable()) {
            throw new BookingConflictException(
                meetingRoomId, 
                bookTime, 
                conflictInfo.getConflictingSlots(), 
                conflictInfo.getConflictType()
            );
        }
        
        // Double-check availability before booking (race condition protection)
        if (!room.isAvailable(bookTime)) {
            throw new BookingConflictException(
                meetingRoomId, 
                bookTime, 
                null, 
                BookingConflictException.ConflictType.EXACT_OVERLAP
            );
        }
        
        boolean isSlotBooked = room.blockSlot(bookTime);
        if (!isSlotBooked) {
            throw new RuntimeException("Failed to book slot for room: " + meetingRoomId);
        }
        
        return new MeetingDetails(meetingRoomId, bookTime);
    }

    @Override
    public Boolean cancel(UUID meetingRoomId, Slot bookTime) {
        MeetingRoom room = meetingRoomHashMap.get(meetingRoomId);
        if (room == null) {
            throw new IllegalArgumentException("Meeting room not found: " + meetingRoomId);
        }
        
        return room.cancelSlot(bookTime);
    }



    @Override
    public List<MeetingRoom> availablity(Integer capacity, Slot bookTime) {
        return meetingRoomList.stream()
                .filter(room -> room.isAvailable(bookTime))
                .collect(Collectors.toList());
    }
}
