package org.example.lowleveldesign.cacheWithEviction;


public final class CacheEntry<V> {
    public final V value;
    public final long expiryMs;
    public CacheEntry(V value, long expiryMs) {
        this.value = value;
        this.expiryMs = expiryMs;
    }
    boolean isExpired(IClock clock) {
        return expiryMs >= 0 && clock.getTimeStamp() >= expiryMs;
    }
}
