package org.example.lowleveldesign.lockerSystem;

public class LockerHold {
    final String holdId;
    final String lockerId;
    final String otp;          // short-lived access code
    final long expiresAtMs;    // TTL
    volatile boolean completed = false;

    LockerHold(String holdId, String lockerId, String otp, long expiresAtMs) {
        this.holdId = holdId; this.lockerId = lockerId; this.otp = otp; this.expiresAtMs = expiresAtMs;
    }
    boolean isExpired() { return System.currentTimeMillis() >= expiresAtMs; }
}
