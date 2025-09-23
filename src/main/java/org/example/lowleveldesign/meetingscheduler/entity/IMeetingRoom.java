package org.example.lowleveldesign.meetingscheduler.entity;

import java.util.List;
import java.util.UUID;

public interface IMeetingRoom {
    Boolean isAvailable(Slot bookingSlot);
    List<Slot> bookSlots();
    Integer getCapacity();
    Boolean isProjectorAvailable();
    Boolean isTouchBoarAvailable();
    String getName();
    UUID getId();
    Boolean blockSlot(Slot bookingSlot);
    Boolean cancelSlot(Slot bookingSlot);
}
