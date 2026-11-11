package com.bohdan.entity.dto.request;

import java.time.LocalDateTime;

public class RouteSegmentsRequestCreation {

    private String stationName;
    private Integer sequenceOrder;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private Integer distanceKm;
}
