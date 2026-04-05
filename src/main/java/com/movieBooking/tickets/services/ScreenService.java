package com.movieBooking.tickets.services;

import com.movieBooking.tickets.entity.Screen;
import com.movieBooking.tickets.entity.Theatre;
import com.movieBooking.tickets.repositories.ScreenRepository;
import com.movieBooking.tickets.repositories.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ScreenService {

    @Autowired
    private ScreenRepository screenRepository;

    @Autowired
    private TheatreRepository theatreRepository;

    public Screen createScreen(Screen screen) {

        if (screen == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Screen is required");
        }
        if (screen.getTheatre() == null || screen.getTheatre().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Theatre id is required");
        }

        Long theatreId = screen.getTheatre().getId();

        Theatre theatre = theatreRepository.findById(theatreId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Theatre not found"));

        screen.setTheatre(theatre);

        return screenRepository.save(screen);
    }
}
