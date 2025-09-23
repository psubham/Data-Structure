package org.example.lowleveldesign.notification_tweet;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Notification {
    private String notificationId; // UUID or deterministic per-rollup window
    private String userId;         // receiver
    private Type type;
    private String targetId;       // tweetId or userId (follow)
    private List<String> actorIds = new ArrayList<>();
    private int actorCount;
    private String preview;
    private String deepLink;
    private long createdAt;
    private boolean read;
    private int channelMask;       // bitmask for enabled channels

    public String getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(String notificationId) {
        this.notificationId = notificationId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public String getTargetId() {
        return targetId;
    }

    public void setTargetId(String targetId) {
        this.targetId = targetId;
    }

    public List<String> getActorIds() {
        return actorIds;
    }

    public void setActorIds(List<String> actorIds) {
        this.actorIds = actorIds;
    }

    public int getActorCount() {
        return actorCount;
    }

    public void setActorCount(int actorCount) {
        this.actorCount = actorCount;
    }

    public String getPreview() {
        return preview;
    }

    public void setPreview(String preview) {
        this.preview = preview;
    }

    public String getDeepLink() {
        return deepLink;
    }

    public void setDeepLink(String deepLink) {
        this.deepLink = deepLink;
    }

    public boolean isRead() {
        return read;
    }

    public void setRead(boolean read) {
        this.read = read;
    }

    public int getChannelMask() {
        return channelMask;
    }

    public void setChannelMask(int channelMask) {
        this.channelMask = channelMask;
    }

    public long getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(long createdAt) {
        this.createdAt = createdAt;
    }

    public Notification() {}
    public static Notification of(String userId, Type t, String targetId, List<String> actors, int count, String preview, String link, long ts, String id) {
        Notification n = new Notification();
        n.userId = userId; n.type = t; n.targetId = targetId;
        n.actorIds = new ArrayList<>(actors); n.actorCount = count;
        n.preview = preview; n.deepLink = link; n.createdAt = ts; n.notificationId = id;
        return n;
    }

    // getters/setters omitted for brevity

    public String getEventKey() {
        // For rollups: stable key by (userId, type, targetId, 10m-bucket)
        long bucket = (createdAt / (10 * 60_000L));
        return "%s|%s|%s|%d".formatted(userId, type.name(), targetId, bucket);
    }

    // equals/hashCode (id-based)
    @Override public boolean equals(Object o){ return o instanceof Notification n && Objects.equals(notificationId, n.notificationId); }
    @Override public int hashCode(){ return Objects.hashCode(notificationId); }
}
