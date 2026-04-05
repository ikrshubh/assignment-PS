package com.movieBooking.tickets.services;

import com.movieBooking.tickets.entity.Theatre;
import com.movieBooking.tickets.entity.TheatrePartner;
import com.movieBooking.tickets.repositories.TheatrePartnerRepository;
import com.movieBooking.tickets.repositories.TheatreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

@Service
public class TheatreService {

    @Autowired
    private TheatrePartnerRepository partnerRepository;

    @Autowired
    private TheatreRepository theatreRepository;

    public Theatre createTheatre(@RequestBody Theatre theatre) {

        if (theatre == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Theatre is required");
        }
        if (theatre.getPartner() == null || theatre.getPartner().getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Partner id is required");
        }

        Long partnerId = theatre.getPartner().getId();

        TheatrePartner partner = partnerRepository.findById(partnerId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Partner not found"));

        theatre.setPartner(partner);

        return theatreRepository.save(theatre);
    }

}
