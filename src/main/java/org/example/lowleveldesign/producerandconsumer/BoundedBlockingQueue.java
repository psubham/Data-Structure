package org.example.lowleveldesign.producerandconsumer;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BoundedBlockingQueue<T> {
    private final Object[] buf;
    private int head = 0, tail = 0, size = 0;
    private final Lock lock = new ReentrantLock();
    private final Condition notEmpty = lock.newCondition();
    private final Condition notFull  = lock.newCondition();

    BoundedBlockingQueue(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException();
        buf = new Object[capacity];

    }

    public void put(T x) throws InterruptedException {
        lock.lock();
        try {
            while (size == buf.length) notFull.await();
            buf[tail] = x;
            tail = (tail + 1) % buf.length;
            size++;
            notEmpty.signal(); // wake one consumer
        } finally { lock.unlock(); }
    }
    @SuppressWarnings("unchecked")
    public T take() throws InterruptedException {
        lock.lock();
        try {
            while (size == 0) notEmpty.await();
            Object x = buf[head];
            buf[head] = null;
            head = (head + 1) % buf.length;
            size--;
            notFull.signal(); // wake one producer
            return (T)x;
        } finally { lock.unlock(); }
    }

    public int size() {
        lock.lock();
        try { return size; } finally { lock.unlock(); }
    }
}
