package com.bohdan.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "route_segments")
@Data
@NoArgsConstructor
public class RouteSegment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "route_id")
    private Route route;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "station_id")
    private Station station;

    private Integer sequenceOrder;

    private LocalDateTime arrivalTime;

    private LocalDateTime departureTime;

    private BigDecimal basePrice;

    @Column(name = "distance")
    private Integer distanceKm;

}