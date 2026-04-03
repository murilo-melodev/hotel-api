package com.murilo.hotel_api.repository;

import com.murilo.hotel_api.model.Booking;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookingRepository {

    private List<Booking> bookings = new ArrayList<>();

    public List<Booking> findAll() {
        return bookings;
    }

    public Booking registerBooking(Booking booking) {
        bookings.add(booking);
        return booking;
    }

    public Optional<Booking> findById(String id) {
        for(Booking booking : bookings) {
            if(booking.getId().equals(id)) {
                return Optional.of(booking);
            }
        }
        return Optional.empty();
    }
}
