package org.example.lowleveldesign.lockerSystem;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Locker {
    final String id;
    final LockerType size;
    private boolean occupied = false;
    private final Lock lock = new ReentrantLock();
    public Locker( String id, LockerType size){
        this.id = id;
        this.size = size;
    }
    boolean tryOccupy() {
        lock.lock();
        try {
            if (occupied) return false;
            occupied = true; return true;
        } finally {
            lock.unlock();
        }
    }
    void release() {
        lock.lock();
        try { occupied = false; } finally { lock.unlock(); }
    }
    boolean isOccupied() { return occupied; }
}
