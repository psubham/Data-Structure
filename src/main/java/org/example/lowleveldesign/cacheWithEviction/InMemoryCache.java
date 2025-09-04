package org.example.lowleveldesign.cacheWithEviction;

public class InMemoryCache<K,V> implements  ICacheApi<K,V>{
    private final IEvictionPolicy<K> policy;
    private final IClock clock;
    private final IStorage<K,V> storage;
    public InMemoryCache(IClock clock, IEvictionPolicy<K> policy, IStorage<K,V> storage){
        this.clock = clock;
        this.policy = policy;
        this.storage = storage;
    }


    @Override
    public V remove(K key) {
        CacheEntry<V> old = storage.remove(key);
        if (old != null) policy.onRemove(key);
        return old == null ? null : old.value;
    }

    @Override
    public V get(K key) {
        CacheEntry<V> e = storage.get(key);
        if (e == null) return null;
        if (e.isExpired(clock)) {
            // Lazy cleanup on access
            storage.remove(key);
            policy.onRemove(key);
            return null;
        }
        policy.onGet(key);
        return e.value;
    }

    @Override
    public boolean contains(K key) {
        return false;
    }

    @Override
    public void put(K key, V value) {
        put(key, value, -1);
    }

    @Override
    public void put(K key, V value, long ttlMillis) {
        long expiry = (ttlMillis < 0) ? -1 : (clock.getTimeStamp() + ttlMillis);

        if (storage.contains(key)) {
            storage.put(key, new CacheEntry<V>(value, expiry));
            policy.onPut(key);
            return;
        }

        while (storage.capacity() == storage.size()) {
            K victim = policy.evictKey();
            if (victim == null) break;
            CacheEntry<V> ce = storage.get(victim);
            if (ce == null) {
                policy.onRemove(victim);
                continue;
            }
            if (ce.isExpired(clock)) {
                storage.remove(victim);
                policy.onRemove(victim);
                continue;
            }
            storage.remove(victim);
            policy.onRemove(victim);
        }

        storage.put(key, new CacheEntry<>(value, expiry));
        policy.onPut(key);
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public int capacity() {
        return 0;
    }
}
