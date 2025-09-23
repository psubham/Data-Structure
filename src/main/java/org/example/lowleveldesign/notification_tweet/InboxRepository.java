package org.example.lowleveldesign.notification_tweet;
import java.util.List;

public interface InboxRepository {
    void bulkInsert(String userId, List<Notification> notifications);
    List<Notification> listNewestFirst(String userId, int limit, String cursor); // cursor = last createdAt/id opaque
    void markRead(String userId, List<String> ids, Long beforeEpochMs);
}
