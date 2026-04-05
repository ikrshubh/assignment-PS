package com.movieBooking.tickets.repositories;

import com.movieBooking.tickets.entity.TheatrePartner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TheatrePartnerRepository extends JpaRepository<TheatrePartner, Long> {
}
