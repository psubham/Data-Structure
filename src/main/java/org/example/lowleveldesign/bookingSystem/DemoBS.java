package org.example.lowleveldesign.bookingSystem;

public class DemoBS {
    public void start(){
        TripInventory inv = new TripInventory(2, 4);

        // Hold seat for B->D (segments 1,2)
        Hold h1 = inv.placeHold(1, 3, 10_000);
        System.out.println("Hold1 seat " + h1.seatNo);

        // Another passenger A->B (segment 0) can still take same seat
        Hold h2 = inv.placeHold(0, 1, 10_000);
        System.out.println("Hold2 seat " + h2.seatNo + " (can be same as Hold1)");

        inv.confirm(h1.holdId);
        inv.confirm(h2.holdId);

        // Trying B->C on the same seat should fail now (no free seat left for that segment range)
        System.out.println("Available for B->C: " + inv.availableSeats(1,2));
    }
}
