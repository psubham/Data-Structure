package org.example.inteview.meetingscheduler.service;

import org.example.inteview.meetingscheduler.inf.MeetingScheduler;
import org.example.inteview.meetingscheduler.entity.MeetingDetails;
import org.example.inteview.meetingscheduler.repo.MeetingRoom;
import org.example.inteview.meetingscheduler.entity.Slot;

import java.util.List;
import java.util.UUID;

/**
 * third party integration can be donbe
 */
public class VirtualRoomScheduler implements MeetingScheduler {
    @Override
    public MeetingDetails book(UUID meetingRoomId, Slot bookTime) {
        return null;
    }

    @Override
    public Boolean cancel(UUID meetingId, Slot bookTime) {
        return null;
    }


    @Override
    public List<MeetingRoom> availablity(Integer capacity, Slot bookTime) {
        return List.of();
    }
}
