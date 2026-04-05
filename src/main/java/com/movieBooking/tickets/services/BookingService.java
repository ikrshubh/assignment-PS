package com.movieBooking.tickets.services;

import com.movieBooking.tickets.dto.BookingRequest;
import com.movieBooking.tickets.entity.Booking;
import com.movieBooking.tickets.entity.Seat;
import com.movieBooking.tickets.entity.SeatStatus;
import com.movieBooking.tickets.entity.Show;
import com.movieBooking.tickets.repositories.BookingRepository;
import com.movieBooking.tickets.repositories.SeatRepository;
import com.movieBooking.tickets.repositories.ShowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    private ShowRepository showRepository;

    @Autowired
    private SeatRepository seatRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Transactional
    public ResponseEntity<?> bookTickets(BookingRequest request) {

        if (request == null) {
            return ResponseEntity.status(400).body("Request body is required");
        }
        if (request.getShowId() == null) {
            return ResponseEntity.status(400).body("showId is required");
        }
        if (request.getSeatNumbers() == null || request.getSeatNumbers().isEmpty()) {
            return ResponseEntity.status(400).body("seatNumbers is required");
        }
        if (request.getUserEmail() == null || request.getUserEmail().isBlank()) {
            return ResponseEntity.status(400).body("userEmail is required");
        }

        Optional<Show> optionalShow = showRepository.findById(request.getShowId());

        if (optionalShow.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("Show not found");
        }

        Show show = optionalShow.get();

        List<Seat> seats = seatRepository
                .findByShowIdAndSeatNumberIn(show.getId(), request.getSeatNumbers());

        if (seats.size() != request.getSeatNumbers().size()) {
            return ResponseEntity
                    .status(404)
                    .body("One or more seats not found");
        }

        for (Seat seat : seats) {
            if (seat.getStatus() == SeatStatus.BOOKED) {
                return ResponseEntity
                        .status(409)
                        .body("Seat " + seat.getSeatNumber() + " already booked");
            }
        }

        for (Seat seat : seats) {
            seat.setStatus(SeatStatus.BOOKED);
        }

        Booking booking = new Booking();
        booking.setUserEmail(request.getUserEmail());
        booking.setShow(show);
        booking.setTotalAmount(show.getPrice() * seats.size());

        bookingRepository.save(booking);

        return ResponseEntity.ok(booking);
    }
}
