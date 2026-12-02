package com.moviebooking.controller;

import com.moviebooking.dto.SeatSelectionRequest;
import com.moviebooking.entity.Booking;
import com.moviebooking.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {
    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/showtimes/{showtimeId}/book")
    @ResponseStatus(HttpStatus.CREATED)
    public Booking book(@PathVariable Long showtimeId,
                        @Valid @RequestBody SeatSelectionRequest request,
                        Authentication authentication) {
        return bookingService.book(showtimeId, request.seatIds(), authentication.getName());
    }

    @GetMapping("/bookings")
    public List<Booking> history(Authentication authentication) {
        return bookingService.history(authentication.getName());
    }

    @PostMapping("/bookings/{bookingId}/cancel")
    public Booking cancel(@PathVariable Long bookingId, Authentication authentication) {
        return bookingService.cancel(bookingId, authentication.getName());
    }
}
