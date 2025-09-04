package org.example.lowleveldesign.cacheWithEviction;

import java.util.HashMap;
import java.util.Map;

public class MemoryStorage<K,V> implements IStorage<K,V>{
    @Override
    public CacheEntry<V> remove(K key) {
        return map.remove(key);
    }

    @Override
    public CacheEntry<V> get(K key) {
        return map.get(key);    }

    @Override
    public boolean contains(K key) {
        return map.containsKey(key);
    }

    @Override
    public void put(K key, CacheEntry<V> value) {
        map.put(key, value);
    }

    @Override
    public int size() {
        return map.size();
    }

    @Override
    public int capacity() {
        return capacity;
    }

    Map<K,CacheEntry<V>> map;
    int capacity;
    public MemoryStorage(int capacity){
        if (capacity <= 0) throw new IllegalArgumentException("capacity must be > 0");
        this.capacity = capacity;
        this.map = new HashMap<>();
    }
}
