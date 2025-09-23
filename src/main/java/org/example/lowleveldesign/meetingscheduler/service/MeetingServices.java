package org.example.lowleveldesign.meetingscheduler.service;

import org.example.lowleveldesign.meetingscheduler.entity.BookingConflictException;
import org.example.lowleveldesign.meetingscheduler.entity.MeetingDetails;
import org.example.lowleveldesign.meetingscheduler.entity.MeetingRequest;
import org.example.lowleveldesign.meetingscheduler.repo.MeetingRoom;
import org.example.lowleveldesign.meetingscheduler.inf.IMeetingService;
import org.example.lowleveldesign.meetingscheduler.inf.INotificationService;
import org.example.lowleveldesign.meetingscheduler.inf.MeetingScheduler;

import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

public  class MeetingServices implements IMeetingService {
    INotificationService notificationService;
    MeetingScheduler meetingScheduler;
    static volatile  MeetingServices  instance;
    static ReentrantLock lock = new ReentrantLock();
    private MeetingServices (){
        // initilise the notification service
    }

    public static MeetingServices getInstance(){
        if(instance == null)
        {
            lock.lock();
            instance = new MeetingServices();
            lock.unlock();
        }
        return instance;
    }

    public void setType(MeetingScheduler scheduler){
        this.meetingScheduler = scheduler;
    }


    @Override
    public MeetingDetails book(MeetingRequest request) {
        try {
            MeetingDetails detail = meetingScheduler.book(request.getMeetingRoomId(), request.getMeetingTime());
            // notificationService.send(request.getEmailIds());
            return detail;
        } catch (BookingConflictException e) {
            // Log the conflict for monitoring
            System.err.println("Booking conflict detected: " + e.getMessage());
            
            // You could implement conflict resolution here
            // For now, we'll re-throw the exception
            throw e;
        } catch (Exception e) {
            System.err.println("Unexpected error during booking: " + e.getMessage());
            throw e;
        }
    }

    @Override
    public Boolean cancel(MeetingRequest request) {
        return meetingScheduler.cancel( request.getMeetingRoomId(), request.getMeetingTime());
    }

    @Override
    public List<MeetingRoom> availablity(MeetingRequest request) {
        return meetingScheduler.availablity( request.getEmailIds().size(), request.getMeetingTime());
    }
}
