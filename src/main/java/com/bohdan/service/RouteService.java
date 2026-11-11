package com.bohdan.service;

import com.bohdan.entity.*;
import com.bohdan.entity.dto.RouteResponse;
import com.bohdan.entity.dto.RouteSegmentDto;
import com.bohdan.entity.dto.RouteSegmentResponse;
import com.bohdan.entity.dto.request.RouteRequest;
import com.bohdan.exceptions.ResourceNotFoundException;
import com.bohdan.repository.RouteRepository;
import com.bohdan.repository.StationRepository;
import com.bohdan.repository.TrainRepository;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RouteService {

    private final RouteRepository routeRepository;
    private final TrainRepository trainRepository;
    private final StationRepository stationRepository;

    @Transactional
    public void createRoute(RouteRequest request) {

        Train train = trainRepository.findById(request.getTrainId())
                .orElseThrow();

        List<Long> stationIds = request.getSegments().stream()
                .map(RouteSegmentDto::getStationId)
                .toList();

        Map<Long, Station> stationMap = stationRepository.findAllById(stationIds).stream()
                .collect(Collectors.toMap(Station::getId, station -> station));

        Route route = new Route();
        route.setName(request.getName());
        route.setDayOfTheWeek(request.getDayOfTheWeek());
        route.setTrain(train);

        request.getSegments().forEach(s -> {
            Station station = stationMap.get(s.getStationId());
            if (station == null) {
                throw new ResourceNotFoundException("Station", s.getStationId());
            }
            RouteSegment routeSegment = createRouteSegment(s, route, station);
            route.addSegments(routeSegment);
        });

        Route saved = routeRepository.save(route);

        RouteResponse routeResponse = new RouteResponse();
        routeResponse.setId(saved.getId());
        routeResponse.setDayOfWeek(saved.getDayOfTheWeek());
        routeResponse.setName(saved.getName());
        saved.getSegments().forEach(s -> {
            RouteSegmentResponse r = convertToRouteSegmentResponse(s);
            routeResponse.addSegment(r);
        });
        routeResponse.setTrainId(saved.getTrain().getId());

    }

    private static @NonNull RouteSegment createRouteSegment(RouteSegmentDto s, Route route, Station station) {
        RouteSegment routeSegment = new RouteSegment();
        routeSegment.setArrivalTime(s.getArrivalTime());
        routeSegment.setDepartureTime(s.getDepartureTime());
        routeSegment.setDistanceKm(s.getDistanceKm());
        routeSegment.setSequenceOrder(s.getSequenceOrder());
        routeSegment.setRoute(route);
        routeSegment.setBasePrice(s.getBasePrice());
        routeSegment.setStation(station);
        return routeSegment;
    }

    private static RouteSegmentResponse convertToRouteSegmentResponse(RouteSegment s) {

        RouteSegmentResponse r = new RouteSegmentResponse();
        r.setArrivalTime(s.getArrivalTime());
        r.setBasePrice(s.getBasePrice());
        r.setDepartureTime(s.getDepartureTime());
        r.setDistanceKm(s.getDistanceKm());
        r.setId(s.getId());
        r.setRouteId(s.getRoute().getId());
        r.setSequenceOrder(s.getSequenceOrder());
        r.setStationId(s.getStation().getId());

        return r;
    }

    @Transactional
    public List<RouteResponse> getAllRoute() {
        return routeRepository.findAll()
                .stream()
                .map(RouteService::getRouteResponse)
                .toList();
    }

    private static @NonNull RouteResponse getRouteResponse(Route r) {
        RouteResponse routeResponse = new RouteResponse();
        routeResponse.setTrainId(r.getTrain().getId());
        routeResponse.setName(r.getName());
        routeResponse.setDayOfWeek(r.getDayOfTheWeek());
        routeResponse.setSegments(r.getSegments()
                .stream()
                .map(RouteService::convertToRouteSegmentResponse)
                .toList());
        return routeResponse;
    }

    public RouteResponse getRouteById(Long id) {
        return getRouteResponse(routeRepository.findById(id).orElseThrow(() ->
                new ResourceNotFoundException("Route", id)));

    }

    public List<RouteResponse> findRouteByStationNames(String from, String to) {

        Station stationFrom = stationRepository.searchStationByName(from).orElse(null);
        Station stationTo = stationRepository.searchStationByName(to).orElse(null);

        if(stationFrom == null){
            return null;
        }

        if(stationTo == null){
            return null;
        }

        return routeRepository.findRoutes(stationFrom.getId(), stationTo.getId())
                .stream()
                .map(RouteService::getRouteResponse)
                .toList();
    }
}
