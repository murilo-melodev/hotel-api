package com.murilo.hotel_api.model;

import java.time.LocalDate;
import java.util.UUID;

public class Booking {

    private String id;
    private String guestName;
    private LocalDate checkIn;
    private LocalDate checkOut;
    private Room room;

    public Booking() {}

    public Booking(String guestName, LocalDate checkIn, Room room, LocalDate checkOut) {
        this.id = UUID.randomUUID().toString();
        this.guestName = guestName;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.room = room;
    }

    public String getId() {
        return id;
    }

    public String getGuestName() {
        return guestName;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public Room getRoom() {
        return room;
    }


}
