package com.bohdan.service;

import com.bohdan.entity.RouteSegment;
import com.bohdan.entity.Station;
import com.bohdan.entity.dto.StationResponse;
import com.bohdan.entity.dto.request.StationRequest;
import com.bohdan.repository.RouteSegmentsRepository;
import com.bohdan.repository.StationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StationService {

    private final StationRepository stationRepository;
    private final RouteSegmentsRepository routeSegmentsRepository;

    public StationService(StationRepository stationRepository, RouteSegmentsRepository routeSegmentsRepository) {
        this.stationRepository = stationRepository;
        this.routeSegmentsRepository = routeSegmentsRepository;
    }

    public List<StationResponse> getAllStations() {
        return stationRepository.findAll().stream().map(this::getStationResponse).toList();
    }

    private StationResponse getStationResponse(Station station) {
        StationResponse stationResponse = new StationResponse();
        stationResponse.setId(station.getId());
        stationResponse.setName(station.getName());
        stationResponse.setRouteSegmentsIds(station.getRouteSegments().stream()
                .map(RouteSegment::getId)
                .toList());
        return stationResponse;
    }

    public Optional<StationResponse> getStationById(Long id) {
        return stationRepository.findById(id)
                .map(this::getStationResponse);

    }

    public Optional<Station> createStation(StationRequest stationRequest) {
        Station station = new Station();
        station.setRouteSegments(routeSegmentsRepository.findAllById(stationRequest.getRouteSegmentsIds()));
        station.setName(stationRequest.getName());

        return Optional.of(stationRepository.save(station));
    }
}
