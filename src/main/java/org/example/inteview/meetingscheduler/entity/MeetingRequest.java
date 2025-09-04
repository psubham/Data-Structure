package org.example.inteview.meetingscheduler.entity;

import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

public class MeetingRequest {
    List<String> emailIds;
    Slot meetingTime;
    UUID meetingRoomId;


    public List<String> getEmailIds() {
        return emailIds;
    }

    public UUID getMeetingRoomId() {
        return meetingRoomId;
    }


    public void setMeetingRoomId(UUID roomID) {
        meetingRoomId = roomID;
    }

    public Slot getMeetingTime() {
        return meetingTime;
    }


    public MeetingRequest(List<String> emailIds, Slot meetingTime, UUID meetingRoomId) {
        this.emailIds = emailIds;
        this.meetingTime = meetingTime;
        this.meetingRoomId = meetingRoomId;
    }
}
