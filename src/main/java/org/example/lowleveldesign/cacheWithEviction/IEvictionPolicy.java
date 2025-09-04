package org.example.lowleveldesign.cacheWithEviction;

public interface IEvictionPolicy<K> {
    void onGet(K key);
    void onPut(K key);
    void onRemove(K key);
    K evictKey();
}
