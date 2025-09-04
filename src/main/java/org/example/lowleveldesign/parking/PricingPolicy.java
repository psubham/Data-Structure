package org.example.lowleveldesign.parking;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class PricingPolicy {
    private final BigDecimal perHourCar;
    private final BigDecimal perHourBike;
    private final BigDecimal perHourTruck;
    private final BigDecimal lostTicketFee;
    private final int freeMinutes;
    private final ZoneId zone;

    public PricingPolicy(BigDecimal perHourCar, BigDecimal perHourBike, BigDecimal perHourTruck,
                         BigDecimal lostTicketFee, int freeMinutes, ZoneId zone) {
        this.perHourCar = perHourCar;
        this.perHourBike = perHourBike;
        this.perHourTruck = perHourTruck;
        this.lostTicketFee = lostTicketFee;
        this.freeMinutes = freeMinutes;
        this.zone = zone;
    }

    public BigDecimal price(Ticket t, boolean lostTicket) {
        if (lostTicket) return lostTicketFee;
        long parkedMin = Math.max(0, (t.exitMs - t.entryMs) / 60000);
        if (parkedMin <= freeMinutes) return BigDecimal.ZERO;

        BigDecimal perHour = switch (t.type) {
            case CAR -> perHourCar;
            case BIKE -> perHourBike;
            case TRUCK -> perHourTruck;
        };

        long billableMinutes = parkedMin - freeMinutes;
        long hours = (billableMinutes + 59) / 60; // ceil

        BigDecimal base = perHour.multiply(BigDecimal.valueOf(hours));

        // simple surge: 1.5x between 18:00-21:00 (based on entry time)
        ZonedDateTime zdt = ZonedDateTime.ofInstant(Instant.ofEpochMilli(t.entryMs), zone);
        int h = zdt.getHour();
        BigDecimal surge = (h >= 18 && h < 21) ? new BigDecimal("1.5") : BigDecimal.ONE;

        return base.multiply(surge).setScale(2, RoundingMode.HALF_UP);
    }
}
