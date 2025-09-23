package org.example.lowleveldesign.meetingscheduler.entity;

import java.time.LocalDateTime;

public class Slot {
    LocalDateTime start;
    LocalDateTime end;
    public Slot(LocalDateTime start, LocalDateTime end){
        this.start = start;
        this.end = end;
    }

    public LocalDateTime getStart() {
        return start;
    }
    public LocalDateTime getEnd() {
        return end;
    }
}
