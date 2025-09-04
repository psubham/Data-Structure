package org.example.lowleveldesign.parking;

public class SystemClock implements Clock { public long nowMillis(){ return System.currentTimeMillis(); } }
