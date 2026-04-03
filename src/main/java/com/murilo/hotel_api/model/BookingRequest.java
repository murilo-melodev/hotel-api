package com.murilo.hotel_api.model;

import java.time.LocalDate;

public class BookingRequest {

    private String roomId;
    private String guestName;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public BookingRequest() {}

    public BookingRequest(String roomId, String guestName, LocalDate checkIn, LocalDate checkOut) {
        this.roomId = roomId;
        this.guestName = guestName;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public String getRoomId() {
        return roomId;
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
}
