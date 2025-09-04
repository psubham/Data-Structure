package org.example.lowleveldesign.parking;

import java.math.BigDecimal;
import java.time.ZoneId;

public class demo {
    public demo() throws InterruptedException {
        var policy = new PricingPolicy(new BigDecimal("50"), new BigDecimal("20"),
                new BigDecimal("80"), new BigDecimal("500"), 30, ZoneId.systemDefault());
        var lot = new ParkingLot(new SystemClock(), policy);
        lot.addSpot("C1", SpotType.CAR);
        lot.addSpot("C2", SpotType.CAR);
        lot.addSpot("B1", SpotType.BIKE);

        var t1 = lot.enter(SpotType.CAR);
        System.out.println("Ticket: " + t1.ticketId + " spot=" + t1.spotId);

        // simulate short stay (likely within free window)
        Thread.sleep(1500);
        var receipt = lot.exit(t1.ticketId, false);
        System.out.println(receipt);
    }
}
