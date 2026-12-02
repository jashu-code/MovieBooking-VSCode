package com.moviebooking.service;

import com.moviebooking.entity.*;
import com.moviebooking.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
public class BookingService {
    private final BookingRepository bookings;
    private final ShowtimeRepository showtimes;
    private final SeatRepository seats;
    private final UserRepository users;

    public BookingService(BookingRepository bookings, ShowtimeRepository showtimes,
                          SeatRepository seats, UserRepository users) {
        this.bookings = bookings;
        this.showtimes = showtimes;
        this.seats = seats;
        this.users = users;
    }

    @Transactional
    public Booking book(Long showtimeId, List<Long> seatIds, String email) {
        if (showtimeId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Showtime ID is required");
        }
        if (seatIds == null || seatIds.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "At least one seat is required");
        }

        var showtime = showtimes.findById(showtimeId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Showtime not found"));
        var user = users.findByEmailIgnoreCase(Objects.requireNonNull(email))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "User not found"));

        var selectedSeats = new ArrayList<>(seats.findAllById(seatIds));
        if (selectedSeats.size() != seatIds.size()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "One or more seats were not found");
        }

        for (Seat seat : selectedSeats) {
            if (!seat.getShowtime().getId().equals(showtimeId)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Seat does not belong to this showtime");
            }
            if (seat.isBooked()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Seat already booked");
            }
        }

        selectedSeats.forEach(seat -> seat.setBooked(true));
        seats.saveAll(selectedSeats);
        var booking = new Booking(user, showtime, new ArrayList<>(selectedSeats));
        booking.simulatePayment(selectedSeats.size() * 250.0);
        return bookings.save(booking);
    }

    public List<Booking> history(String email) {
        return bookings.findByUserEmailIgnoreCase(email);
    }

    @Transactional
    public Booking cancel(Long bookingId, String email) {
        if (bookingId == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Booking ID is required");
        }
        var booking = bookings.findById(bookingId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Booking not found"));
        if (!booking.getUser().getEmail().equalsIgnoreCase(email)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Cannot cancel another user's booking");
        }
        if ("CANCELLED".equals(booking.getStatus())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Booking already cancelled");
        }
        booking.getSeats().forEach(seat -> seat.setBooked(false));
        var cancelledSeats = new ArrayList<>(booking.getSeats());
        seats.saveAll(cancelledSeats);
        booking.cancel();
        return bookings.save(booking);
    }
}
