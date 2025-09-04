package org.example.lowleveldesign.cacheWithEviction;

public interface IStorage<K,V> {
    CacheEntry<V> remove(K key);
    CacheEntry<V> get(K key);
    boolean contains(K key);
    void put(K key, CacheEntry<V> value);
    int size();
    int capacity();
}
