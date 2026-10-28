package com.bohdan.entity.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class RouteSegmentDto {

    private Long routeId;
    private Long stationId;
    private LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private BigDecimal basePrice;
    private int distanceKm;
    private int sequenceOrder;

}
