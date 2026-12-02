package com.moviebooking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    private User user;

    @ManyToOne(optional = false)
    private Showtime showtime;

    @ManyToMany
    @JoinTable(name = "booking_seats",
            joinColumns = @JoinColumn(name = "booking_id"),
            inverseJoinColumns = @JoinColumn(name = "seat_id"))
    private List<Seat> seats = new ArrayList<>();

    @Column(nullable = false)
    private String status = "CONFIRMED";

    @Column(nullable = false)
    private String paymentStatus = "PENDING";

    @Column
    private String paymentReference;

    @Column(nullable = false)
    private double amount;

    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    protected Booking() {}

    public Booking(User user, Showtime showtime, List<Seat> seats) {
        this.user = user;
        this.showtime = showtime;
        this.seats = seats;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Showtime getShowtime() { return showtime; }
    public List<Seat> getSeats() { return seats; }
    public String getStatus() { return status; }
    public String getPaymentStatus() { return paymentStatus; }
    public String getPaymentReference() { return paymentReference; }
    public double getAmount() { return amount; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void cancel() { this.status = "CANCELLED"; }

    public void simulatePayment(double amount) {
        this.amount = amount;
        this.paymentStatus = "PAID";
        this.paymentReference = "PAY-" + java.util.UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
