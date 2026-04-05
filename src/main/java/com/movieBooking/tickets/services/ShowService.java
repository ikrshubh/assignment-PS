package com.movieBooking.tickets.services;

import com.movieBooking.tickets.entity.*;
import com.movieBooking.tickets.repositories.MovieRepository;
import com.movieBooking.tickets.repositories.ScreenRepository;
import com.movieBooking.tickets.repositories.SeatRepository;
import com.movieBooking.tickets.repositories.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ShowService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Transactional
    public Show createShow(Show show) {

        if (show == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Show is required");
        }
        if (show.getMovie() == null || show.getMovie().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Movie id is required");
        }
        if (show.getScreen() == null || show.getScreen().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Screen id is required");
        }

        // Fetch full Movie
        Movie movie = movieRepository.findById(show.getMovie().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movie not found"));

        // Fetch full Screen
        Screen screen = screenRepository.findById(show.getScreen().getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Screen not found"));

        show.setMovie(movie);
        show.setScreen(screen);

        Show savedShow = showRepository.save(show);

        allocateSeats(savedShow, screen.getTotalSeats());

        return savedShow;
    }

    private void allocateSeats(Show show, Integer totalSeats) {

        if (totalSeats == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Screen totalSeats is not configured");
        }

        for (int i = 1; i <= totalSeats; i++) {
            Seat seat = new Seat();
            seat.setShow(show);
            seat.setSeatNumber("S" + i);
            seat.setStatus(SeatStatus.AVAILABLE);
            seatRepository.save(seat);
        }
    }
}
