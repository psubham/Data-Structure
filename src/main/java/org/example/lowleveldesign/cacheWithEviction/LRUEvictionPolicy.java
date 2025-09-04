package org.example.lowleveldesign.cacheWithEviction;

import java.util.Iterator;
import java.util.LinkedHashMap;

public class LRUEvictionPolicy<K> implements IEvictionPolicy<K>{
    private final LinkedHashMap<K, Boolean> order;
    public LRUEvictionPolicy() {
        this.order = new LinkedHashMap<>(16, 0.75f, true);
    }

    @Override
    public void onGet(K key) {
        if (order.containsKey(key)) {
            touch(key);
            order.get(key);
        }
    }
    private void touch(K key){
        order.remove(key);
        onPut(key);
    }

    @Override
    public void onPut(K key) {
        order.put(key, Boolean.TRUE);
        touch(key);
    }

    @Override
    public void onRemove(K key) {
        order.remove(key);
    }

    @Override
    public K evictKey() {
        Iterator<K> it = order.keySet().iterator();
        if (!it.hasNext()) return null;
        return it.next();    }
}
