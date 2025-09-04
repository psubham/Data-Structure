package org.example.lowleveldesign.tinyUrl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryUrlRepository implements UrlRepository {
    private final Map<String, String> shortToLong = new ConcurrentHashMap<>();
    private final Map<String, String> longToShort = new ConcurrentHashMap<>();

    public void save(String shortCode, String longUrl) {
        shortToLong.put(shortCode, longUrl);
        longToShort.put(longUrl, shortCode);
    }

    public String getShortByLong(String longUrl) {
        return longToShort.get(longUrl);
    }

    public String getLongByShort(String shortCode) {
        return shortToLong.get(shortCode);
    }
}

