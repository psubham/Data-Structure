package org.example.lowleveldesign.tinyUrl;

public interface UrlRepository {
    void save(String shortCode, String longUrl);
    String getShortByLong(String longUrl);
    String getLongByShort(String shortCode);
}

