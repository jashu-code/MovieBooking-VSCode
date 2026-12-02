package com.moviebooking.config;

import com.moviebooking.entity.*;
import com.moviebooking.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seedCatalog(MovieRepository movies, TheatreRepository theatres,
                                  ShowtimeRepository showtimes, SeatRepository seats) {
        return args -> {
            if (movies.count() > 0) return;

            Movie avengers = movies.save(new Movie("Avengers: Doomsday", "Earth's mightiest heroes unite against a devastating new threat.", 150));
            Movie spiderMan = movies.save(new Movie("Spider-Man: Brand New Day", "Peter Parker begins a new chapter after the world forgets his name.", 140));
            Movie odyssey = movies.save(new Movie("The Odyssey", "A cinematic epic following Odysseus on his dangerous journey home.", 155));
            Movie mandalorian = movies.save(new Movie("The Mandalorian and Grogu", "A lone bounty hunter protects Grogu across the galaxy.", 130));
            Movie supergirl = movies.save(new Movie("Supergirl", "Kara Zor-El begins her journey across the galaxy and beyond Krypton.", 135));
            Movie toyStory = movies.save(new Movie("Toy Story 5", "Woody and Buzz face a new challenge from the digital world.", 100));

            Theatre mumbai = theatres.save(new Theatre("Cineplex Central", "Mumbai", "Lower Parel, Mumbai", 19.0060, 72.8311));
            Theatre delhi = theatres.save(new Theatre("PVR City Centre", "Delhi", "Connaught Place, New Delhi", 28.6315, 77.2167));
            Theatre bengaluru = theatres.save(new Theatre("Inox Galaxy", "Bengaluru", "Brigade Road, Bengaluru", 12.9716, 77.5946));

            for (Movie movie : new Movie[]{avengers, spiderMan, odyssey, mandalorian, supergirl, toyStory}) {
                for (Theatre theatre : new Theatre[]{mumbai, delhi, bengaluru}) {
                    Showtime showtime = showtimes.save(new Showtime(movie, theatre,
                            LocalDateTime.now().plusDays(1).withHour(18).withMinute(30).withSecond(0).withNano(0), "Screen 1"));
                    for (char row = 'A'; row <= 'C'; row++) {
                        for (int number = 1; number <= 8; number++) {
                            seats.save(new Seat(showtime, row + String.valueOf(number)));
                        }
                    }
                }
            }
        };
    }
}
