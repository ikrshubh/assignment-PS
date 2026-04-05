package com.movieBooking.tickets.controller;

import com.movieBooking.tickets.entity.TheatrePartner;
import com.movieBooking.tickets.repositories.TheatrePartnerRepository;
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
@RequestMapping("/partners")
public class PartnerController {

    @Autowired
    private TheatrePartnerRepository repository;

    @PostMapping
    public TheatrePartner register(@RequestBody(required = false) TheatrePartner partner) {
        if (partner == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request body is required");
        }
        partner.setActive(true);
        return repository.save(partner);
    }

    @GetMapping
    public List<TheatrePartner> getAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public TheatrePartner getById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Partner not found"));
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Partner not found");
        }
        repository.deleteById(id);
        return "Partner deleted successfully";
    }
}
