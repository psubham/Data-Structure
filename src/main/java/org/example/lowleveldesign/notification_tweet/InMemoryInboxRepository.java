package org.example.lowleveldesign.notification_tweet;


import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryInboxRepository implements InboxRepository {
    // userId -> TreeMap<createdAt desc, List<Notification>>
    private final Map<String, NavigableMap<Long, List<Notification>>> store = new ConcurrentHashMap<>();

    @Override
    public void bulkInsert(String userId, List<Notification> notifications) {
        var map = store.computeIfAbsent(userId, k -> new TreeMap<>(Comparator.reverseOrder()));
        for (var n : notifications) {
            map.computeIfAbsent(n.getCreatedAt(), k -> new ArrayList<>()).add(n);
        }
    }

    @Override
    public List<Notification> listNewestFirst(String userId, int limit, String cursor) {
        NavigableMap<Long, List<Notification>> map = store.getOrDefault(userId, new TreeMap<>(Comparator.reverseOrder()));
        long startKey = Long.MAX_VALUE;
        if (cursor != null && !cursor.isBlank()) startKey = Long.parseLong(cursor);
        var it = map.tailMap(startKey, true).entrySet().iterator();
        List<Notification> out = new ArrayList<>(limit);
        while (it.hasNext() && out.size() < limit) out.addAll(it.next().getValue());
        return out.stream().limit(limit).collect(Collectors.toList());
    }

    @Override
    public void markRead(String userId, List<String> ids, Long beforeEpochMs) {
        var map = store.get(userId);
        if (map == null) return;
        for (var e : map.entrySet()) {
            if (beforeEpochMs != null && e.getKey() > beforeEpochMs) continue;
            for (var n : e.getValue()) {
                if ((ids != null && ids.contains(n.getNotificationId())) || beforeEpochMs != null) {
                    n.setRead(true);
                }
            }
        }
    }
}

