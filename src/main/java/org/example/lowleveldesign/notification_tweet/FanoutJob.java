package org.example.lowleveldesign.notification_tweet;


public class FanoutJob {
    public Type type;
    public String receiverUserId;  // partition key (for Kafka)
    public String actorUserId;     // who caused it (liker, tweeter, etc.)
    public String targetId;        // tweetId or userId
    public String eventId;         // upstream id for idempotency
    public long ts;

    public static FanoutJob of(Type t, String recv, String actor, String target, String eventId, long ts){
        FanoutJob j = new FanoutJob();
        j.type = t; j.receiverUserId = recv; j.actorUserId = actor; j.targetId = target; j.eventId = eventId; j.ts = ts;
        return j;
    }
}
