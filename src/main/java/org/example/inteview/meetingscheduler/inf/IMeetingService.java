package org.example.inteview.meetingscheduler.inf;

import org.example.inteview.meetingscheduler.entity.MeetingDetails;
import org.example.inteview.meetingscheduler.entity.MeetingRequest;
import org.example.inteview.meetingscheduler.repo.MeetingRoom;

import java.util.List;

public interface IMeetingService {
    MeetingDetails book(MeetingRequest request);
    Boolean cancel(MeetingRequest request);
    List<MeetingRoom> availablity(MeetingRequest request);
}
