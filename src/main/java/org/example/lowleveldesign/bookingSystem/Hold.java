package org.example.lowleveldesign.bookingSystem;

final class Hold {
    final String holdId;
    final int seatNo;
    final int fromIdx;
    final int toIdx;
    final long expiresAtMs;
    HoldState state = HoldState.HELD;
    Hold(String id, int seatNo, int fromIdx, int toIdx, long exp) {
        this.holdId = id; this.seatNo = seatNo; this.fromIdx = fromIdx; this.toIdx = toIdx; this.expiresAtMs = exp;
    }
    boolean expired() { return System.currentTimeMillis() >= expiresAtMs; }
}
