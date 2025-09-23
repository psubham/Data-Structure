package org.example.lowleveldesign.notification_tweet;

import java.util.*;
import java.util.stream.Collectors;

public class RollupService {

    public List<Notification> coalesce(String userId, List<FanoutJob> jobs) {
        // Group by (type, targetId) for rollups
        Map<String, List<FanoutJob>> byKey = jobs.stream()
                .collect(Collectors.groupingBy(j -> j.type.name() + "|" + j.targetId));

        List<Notification> out = new ArrayList<>();
        long now = System.currentTimeMillis();

        for (var e : byKey.entrySet()) {
            var group = e.getValue();
            var type = group.get(0).type;
            var targetId = group.get(0).targetId;

            // Distinct actors, cap to 5 in preview
            List<String> actors = group.stream().map(j -> j.actorUserId).distinct().limit(5).toList();
            int actorCount = (int) group.stream().map(j -> j.actorUserId).distinct().count();

            String preview = switch (type) {
                case LIKE_ROLLUP -> actorsPreview(actors, actorCount, "liked your tweet");
                case RETWEET_ROLLUP -> actorsPreview(actors, actorCount, "retweeted your tweet");
                case MENTION -> actorsPreview(actors, actorCount, "mentioned you");
                default -> "Activity on your tweet";
            };

            String id = UUID.randomUUID().toString(); // or deterministic for idempotency
            Notification n = Notification.of(
                    userId, toRollupType(type), targetId, actors, actorCount,
                    preview, "/tweet/" + targetId, now, id
            );
            out.add(n);
        }
        return out;
    }

    private Type toRollupType(Type t) {
        return switch (t) {
            case LIKE_ROLLUP, RETWEET_ROLLUP, MENTION, FOLLOW_TWEET, KEYWORD_ALERT, SYSTEM -> t;
            default -> t;
        };
    }

    private static String actorsPreview(List<String> actors, int count, String action) {
        if (actors.isEmpty()) return action;
        if (count <= actors.size()) return String.join(", ", actors) + " " + action;
        return actors.get(0) + ", " + actors.get(1) + " and " + (count - 2) + " others " + action;
    }
}
