package com.bohdan.entity.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RouteSegmentResponse {

    private Long id;
    private Long routeId;
    private Long stationId;
    private Integer sequenceOrder;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private BigDecimal basePrice;
    private Integer distanceKm;
}
