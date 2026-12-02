package com.moviebooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "seats", uniqueConstraints = @UniqueConstraint(columnNames = {"showtime_id", "seat_number"}))
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "showtime_id")
    private Showtime showtime;

    @Column(name = "seat_number", nullable = false)
    private String seatNumber;

    @Column(nullable = false)
    private boolean booked;

    @Version
    private Long version;

    protected Seat() {}

    public Seat(Showtime showtime, String seatNumber) {
        this.showtime = showtime;
        this.seatNumber = seatNumber;
        this.booked = false;
    }

    public Long getId() { return id; }
    public Showtime getShowtime() { return showtime; }
    public String getSeatNumber() { return seatNumber; }
    public boolean isBooked() { return booked; }
    public void setBooked(boolean booked) { this.booked = booked; }
}
