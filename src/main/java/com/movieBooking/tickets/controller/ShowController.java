package com.movieBooking.tickets.controller;

import com.movieBooking.tickets.entity.Show;
import com.movieBooking.tickets.repositories.ShowRepository;
import com.movieBooking.tickets.services.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/shows")
public class ShowController {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private ShowService showService;

    @PostMapping
    public Show createShow(@RequestBody(required = false) Show show) {
        if (show == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        return showService.createShow(show);
    }

    @GetMapping
    public List<Show> getAll() {
        return showRepository.findAll();
    }

    @GetMapping("/{id}")
    public Show getById(@PathVariable Long id) {
        return showRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Show not found"));
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        if (!showRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Show not found");
        }
        showRepository.deleteById(id);
        return "Show deleted successfully";
    }
}
