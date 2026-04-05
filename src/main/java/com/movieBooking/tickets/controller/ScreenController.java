package com.movieBooking.tickets.controller;

import com.movieBooking.tickets.entity.Screen;
import com.movieBooking.tickets.repositories.ScreenRepository;
import com.movieBooking.tickets.services.ScreenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/screens")
public class ScreenController {

    @Autowired
    private ScreenService screenService;

    @Autowired
    private ScreenRepository screenRepository;

    @PostMapping
    public Screen create(@RequestBody(required = false) Screen screen) {
        if (screen == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        return screenService.createScreen(screen);
    }

    @GetMapping
    public List<Screen> getAll() {
        return screenRepository.findAll();
    }

    @GetMapping("/{id}")
    public Screen getById(@PathVariable Long id) {
        return screenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Screen not found"));
    }


    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        screenRepository.deleteById(id);
        return "Screen deleted successfully";
    }
}
