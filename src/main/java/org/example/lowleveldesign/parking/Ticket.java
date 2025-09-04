package org.example.lowleveldesign.parking;

import java.util.UUID;

public class Ticket {
    public final String ticketId = UUID.randomUUID().toString();
    public final String spotId;
    public final SpotType type;
    public final long entryMs;
    public long exitMs = -1;
    public TicketState state = TicketState.ACTIVE;
    public Ticket(String spotId, SpotType type, long entryMs){ this.spotId=spotId; this.type=type; this.entryMs=entryMs; }
}
