package com.moviebooking.controller;

import com.moviebooking.entity.Movie;
import com.moviebooking.entity.Seat;
import com.moviebooking.entity.Showtime;
import com.moviebooking.entity.Theatre;
import com.moviebooking.repository.MovieRepository;
import com.moviebooking.repository.SeatRepository;
import com.moviebooking.repository.ShowtimeRepository;
import com.moviebooking.repository.TheatreRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CatalogController {
    private final MovieRepository movies;
    private final ShowtimeRepository showtimes;
    private final SeatRepository seats;
    private final TheatreRepository theatres;

    public CatalogController(MovieRepository movies, ShowtimeRepository showtimes,
                             SeatRepository seats, TheatreRepository theatres) {
        this.movies = movies;
        this.showtimes = showtimes;
        this.seats = seats;
        this.theatres = theatres;
    }

    @GetMapping("/movies")
    public List<Movie> movies() {
        return movies.findAll();
    }

    @GetMapping("/showtimes")
    public List<Showtime> showtimes() {
        return showtimes.findAll();
    }

    @GetMapping("/showtimes/{showtimeId}/seats")
    public List<Seat> seats(@PathVariable Long showtimeId) {
        return seats.findByShowtimeId(showtimeId);
    }

    @GetMapping("/theatres")
    public List<Theatre> theatres() {
        return theatres.findAll();
    }

    @PostMapping("/theatres")
    @ResponseStatus(HttpStatus.CREATED)
    public Theatre createTheatre(@RequestBody Theatre theatre) {
        if (theatre == null || theatre.getName() == null || theatre.getCity() == null) {
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.BAD_REQUEST, "Theatre name and city are required");
        }
        return theatres.save(java.util.Objects.requireNonNull(theatre));
    }
}
