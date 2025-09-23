package org.example.lowleveldesign.meetingscheduler.inf;

import org.example.lowleveldesign.meetingscheduler.entity.MeetingDetails;
import org.example.lowleveldesign.meetingscheduler.entity.MeetingRequest;
import org.example.lowleveldesign.meetingscheduler.repo.MeetingRoom;

import java.util.List;

public interface IMeetingService {
    MeetingDetails book(MeetingRequest request);
    Boolean cancel(MeetingRequest request);
    List<MeetingRoom> availablity(MeetingRequest request);
}
