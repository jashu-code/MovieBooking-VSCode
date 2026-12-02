package com.moviebooking.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "showtimes")
public class Showtime {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "movie_id")
    private Movie movie;

    @ManyToOne(optional = false)
    @JoinColumn(name = "theatre_id")
    private Theatre theatre;

    @Column(nullable = false)
    private LocalDateTime startsAt;

    @Column(nullable = false)
    private String screenName;

    protected Showtime() {}

    public Showtime(Movie movie, Theatre theatre, LocalDateTime startsAt, String screenName) {
        this.movie = movie;
        this.theatre = theatre;
        this.startsAt = startsAt;
        this.screenName = screenName;
    }

    public Long getId() { return id; }
    public Movie getMovie() { return movie; }
    public Theatre getTheatre() { return theatre; }
    public LocalDateTime getStartsAt() { return startsAt; }
    public String getScreenName() { return screenName; }
}
