package com.murilo.hotel_api.service;

import com.murilo.hotel_api.model.Booking;
import com.murilo.hotel_api.model.Room;
import com.murilo.hotel_api.repository.BookingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomService roomService;

    public BookingService(BookingRepository bookingRepository, RoomService roomService) {
        this.bookingRepository = bookingRepository;
        this.roomService = roomService;
    }

    public List<Booking> listAll() {
        return bookingRepository.findAll();
    }

    public Booking findById(String id) {
        Optional<Booking> booking = bookingRepository.findById(id);
        if(booking.isEmpty()) {
            throw new IllegalArgumentException("Booking not found");
        }
        return booking.get();
    }

    public Booking createBooking(String roomId, String guestName, LocalDate checkIn,
                                 LocalDate checkOut) {
        Room room = roomService.findRoomById(roomId);

        if (!room.isAvailable()) {
            throw new IllegalArgumentException("Room is not available");
        }
        if(checkOut.isBefore(checkIn)) {
            throw new IllegalArgumentException("Check out date cannot be before check in");
        }

        Booking booking = new Booking(guestName, checkIn, room, checkOut);
        return bookingRepository.registerBooking(booking);
        }
    }

