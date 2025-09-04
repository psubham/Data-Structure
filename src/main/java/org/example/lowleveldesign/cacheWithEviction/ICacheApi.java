package org.example.lowleveldesign.cacheWithEviction;

public interface ICacheApi<K,V> {
    V remove(K key);
    V get(K key);
    boolean contains(K key);
    void put(K key, V value);
    void put(K key, V value, long ttl);
    int size();
    int capacity();
}
