package com.bohdan.repository;

import com.bohdan.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    List<Ticket> findAllByUserId(int userId);

    boolean existsByRouteIdAndSeatId(int routeId, int seatId);

    Optional<Ticket> findByRouteIdAndSeatId(int routeId, int seatId);
}