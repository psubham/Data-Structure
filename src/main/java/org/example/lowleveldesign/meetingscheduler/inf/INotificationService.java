package org.example.lowleveldesign.meetingscheduler.inf;

import java.util.List;

public interface INotificationService {
    void send(List<String> emailIds);
}
