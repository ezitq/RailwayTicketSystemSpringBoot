package com.bohdan.controller;

import com.bohdan.entity.dto.StationResponse;
import com.bohdan.entity.dto.request.StationRequest;
import com.bohdan.exceptions.ResourceNotFoundException;
import com.bohdan.service.StationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/station")
public class StationController {

    private final StationService stationService;

    public StationController(StationService stationService) {
        this.stationService = stationService;
    }

    @GetMapping
    public ResponseEntity<List<StationResponse>> getAllStations() {

        return ResponseEntity.ok(stationService.getAllStations());

    }

    @PostMapping
    public ResponseEntity<String> createStation(@RequestBody StationRequest stationRequest) {
        if(stationService.createStation(stationRequest).isEmpty()){
            return new ResponseEntity<>("Station creation failed", HttpStatus.EXPECTATION_FAILED);
        }
        return new ResponseEntity<>("Station created successfully", HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StationResponse> getStationById(@PathVariable Long id) {
        return stationService.getStationById(id).map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("Station", id));
    }

    @PutMapping
    public void addRouteSegment() {
    }

}
