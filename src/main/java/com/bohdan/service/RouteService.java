package com.bohdan.service;

import com.bohdan.config.TariffProperties;
import com.bohdan.entity.*;
import com.bohdan.entity.dto.DailyMinPriceDto;
import com.bohdan.entity.dto.RouteResponseDto;
import com.bohdan.repository.RouteRepository;
import com.bohdan.repository.StationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.Duration;
import java.time.LocalTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RouteService {

    private final RouteRepository routeRepository;
    private final SeatService seatService;

    public RouteService(RouteRepository routeRepository, SeatService seatService) {
        this.routeRepository = routeRepository;
        this.seatService = seatService;
    }

    public List<RouteResponseDto> findRouteByStations(int departureStationId, int arrivalStationId) {
        List<Route> routes = routeRepository.findRoutesBetweenStations(departureStationId, arrivalStationId);

        return routes.stream()
                .map(route -> convertToResponseDto(route, departureStationId, arrivalStationId))
                .filter(Objects::nonNull) // Відсікаємо біті дані, якщо сегменти не знайшлися
                .toList();
    }

    private RouteResponseDto convertToResponseDto(Route route, int depId, int arrId) {
        // Знаходимо сегмент посадки користувача
        RouteSegment depSegment = route.getSegments().stream()
                .filter(s -> s.getStation().getId() == depId)
                .findFirst()
                .orElse(null);

        // Знаходимо сегмент висадки користувача
        RouteSegment arrSegment = route.getSegments().stream()
                .filter(s -> s.getStation().getId() == arrId)
                .findFirst()
                .orElse(null);

        if (depSegment == null || arrSegment == null) {
            return null;
        }

        LocalTime depTime = depSegment.getDepartureTime() != null ? depSegment.getDepartureTime() : depSegment.getArrivalTime();
        LocalTime arrTime = arrSegment.getArrivalTime() != null ? arrSegment.getArrivalTime() : arrSegment.getDepartureTime();
        String durationStr = calculateDuration(depTime, arrTime);
        BigDecimal price = route.getSegments().stream()
                .filter(routeSegment ->
                        routeSegment.getSequenceOrder() >= depSegment.getSequenceOrder()
                                && routeSegment.getSequenceOrder() < arrSegment.getSequenceOrder())
                .map(RouteSegment::getBasePrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new RouteResponseDto(
                route.getId(),
                route.getName(),
                depSegment.getStation().getName(),
                depTime,
                arrSegment.getStation().getName(),
                arrTime,
                durationStr,
                "",
                seatService.findAmountOfSeatsByTrainId(route.getTrain().getId()),
                price,
                route.getDayOfTheWeek()
        );
    }

    private String calculateDuration(LocalTime start, LocalTime end) {
        if (start == null || end == null) return "0 год 00 хв";

        Duration duration = Duration.between(start, end);
        if (duration.isNegative()) {
            // Якщо поїзд приїжджає на наступну добу
            duration = duration.plusDays(1);
        }

        long hours = duration.toHours();
        long minutes = duration.toMinutesPart();
        return String.format("%d год %02d хв", hours, minutes);
    }

    public Train getTrainByRouteId(int routeId) {

        return routeRepository.findById(routeId)
                .orElseThrow(() -> new IllegalArgumentException("No such route"))
                .getTrain();
    }
}
