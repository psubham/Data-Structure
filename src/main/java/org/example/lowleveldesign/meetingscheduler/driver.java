package org.example.lowleveldesign.meetingscheduler;

import org.example.lowleveldesign.meetingscheduler.entity.MeetingDetails;
import org.example.lowleveldesign.meetingscheduler.entity.MeetingRequest;
import org.example.lowleveldesign.meetingscheduler.inf.MeetingScheduler;
import org.example.lowleveldesign.meetingscheduler.repo.MeetingRoom;
import org.example.lowleveldesign.meetingscheduler.entity.Slot;
import org.example.lowleveldesign.meetingscheduler.service.MeetingRoomScheduler;
import org.example.lowleveldesign.meetingscheduler.service.MeetingServices;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
// puneet@zeta.tech
public class driver {
    public void test() {
        MeetingServices meetingServices = MeetingServices.getInstance();
        List<String> id = new ArrayList<>();
        id.add("test");
        Slot time = new Slot(LocalDateTime.now().minus(1, ChronoUnit.HOURS), LocalDateTime.now());
        MeetingRequest meetingRequest = new MeetingRequest(id, time, UUID.randomUUID());
        MeetingScheduler physical = new MeetingRoomScheduler();
        meetingServices.setType(physical);

        List<MeetingRoom> rooms = meetingServices.availablity(meetingRequest);
        meetingRequest.setMeetingRoomId(rooms.getFirst().getId());


        MeetingDetails detail = meetingServices.book(meetingRequest);
        System.out.println(detail.toString());


        Slot time2 = new Slot(LocalDateTime.now().minus(1, ChronoUnit.HOURS), LocalDateTime.now());

        MeetingRequest meetingRequest2 = new MeetingRequest(id, time, UUID.randomUUID());
        rooms = meetingServices.availablity(meetingRequest);
        if(rooms == null ){
            System.out.println("No room Available");        }
        else{
            meetingRequest.setMeetingRoomId(rooms.getFirst().getId());
            MeetingDetails detail2 = meetingServices.book(meetingRequest);
            System.out.println(detail2.toString());
        }

    }
}
