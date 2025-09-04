package org.example.inteview.meetingscheduler.inf;

import org.example.inteview.meetingscheduler.entity.MeetingDetails;
import org.example.inteview.meetingscheduler.repo.MeetingRoom;
import org.example.inteview.meetingscheduler.entity.Slot;

import java.util.List;
import java.util.UUID;

/*
Duplicate request for same room rejection
 */
public interface MeetingScheduler {
    MeetingDetails book(UUID meetingRoomId, Slot bookTime);
    Boolean cancel(UUID meetingId,  Slot bookTime);
    List<MeetingRoom> availablity(Integer capacity, Slot bookTime);
}
