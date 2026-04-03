package com.murilo.hotel_api.controller;

import com.murilo.hotel_api.model.Booking;
import com.murilo.hotel_api.model.BookingRequest;
import com.murilo.hotel_api.service.BookingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @GetMapping
    public List<Booking> listAllBookings() {
        return bookingService.listAll();
    }

    @GetMapping("/{id}")
    public Booking findByIdBookings (@PathVariable String id) {
        return bookingService.findById(id);
    }

    @PostMapping
    public Booking createBooking(@RequestBody BookingRequest request) {
        return bookingService.createBooking(request.getRoomId(), request.getGuestName(),
                                             request.getCheckIn(), request.getCheckOut());
    }

}
