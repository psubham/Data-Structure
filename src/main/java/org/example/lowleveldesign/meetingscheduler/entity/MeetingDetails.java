package org.example.lowleveldesign.meetingscheduler.entity;

import java.util.UUID;

/**
 * Meeting book details
 */
public final class MeetingDetails {
    UUID roomId;
    Slot slot;

    public MeetingDetails(UUID roomId, Slot slot) {
        this.roomId = roomId;
        this.slot = slot;
    }

    @Override
    public String toString() {
        return "MeetingDetails{" +
                "roomId=" + roomId +
                ", start=" + slot.start +
                ", start=" + slot.end +
                '}';
    }
}
