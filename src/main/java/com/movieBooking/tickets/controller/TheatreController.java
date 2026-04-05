package com.movieBooking.tickets.controller;

import com.movieBooking.tickets.entity.Theatre;
import com.movieBooking.tickets.repositories.TheatreRepository;
import com.movieBooking.tickets.services.TheatreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/theatres")
public class TheatreController {

    @Autowired
    private TheatreService theatreService;

    @Autowired
    private TheatreRepository theatreRepository;

    @PostMapping
    public Theatre createTheatre(@RequestBody(required = false) Theatre theatre) {
        if (theatre == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        return theatreService.createTheatre(theatre);
    }

    @GetMapping
    public List<Theatre> getAll() {
        return theatreRepository.findAll();
    }

    @GetMapping("/{id}")
    public Theatre getById(@PathVariable Long id) {
        return theatreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Theatre not found"));
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        theatreRepository.deleteById(id);
        return "Theatre deleted successfully";
    }
}
