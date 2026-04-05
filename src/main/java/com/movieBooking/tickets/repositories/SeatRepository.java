package com.movieBooking.tickets.repositories;

import com.movieBooking.tickets.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByShowIdAndSeatNumberIn(Long showId, List<String> seatNumbers);
}
