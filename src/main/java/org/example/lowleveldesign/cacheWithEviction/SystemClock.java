package org.example.lowleveldesign.cacheWithEviction;

public class SystemClock implements  IClock{
    @Override
    public long getTimeStamp() {
        return System.currentTimeMillis();
    }
}
