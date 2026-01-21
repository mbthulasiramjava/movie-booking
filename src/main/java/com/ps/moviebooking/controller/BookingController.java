package com.ps.moviebooking.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ps.moviebooking.dto.BookingRequest;
import com.ps.moviebooking.entity.Booking;
import com.ps.moviebooking.service.BookingService;

@RestController
@RequestMapping("/api/v1/customers/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    // Book tickets in advance
    @PostMapping
    public Booking bookTickets(@RequestBody BookingRequest request) {
        return bookingService.bookTickets(
                request.getShowId(),
                request.getSeats(),
                request.getCustomerId()
        );
    }

    // View booking
    @GetMapping("/{id}")
    public Booking getBooking(@PathVariable Long id) {
        return bookingService.getBooking(id);
    }
}
