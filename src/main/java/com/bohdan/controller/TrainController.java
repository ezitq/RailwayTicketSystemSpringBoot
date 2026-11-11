package com.bohdan.controller;

import com.bohdan.entity.dto.TrainResponse;
import com.bohdan.entity.dto.request.TrainRequest;
import com.bohdan.exceptions.ResourceNotFoundException;
import com.bohdan.service.TrainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RequestMapping("/api/trains")
@RequiredArgsConstructor
@RestController
public class TrainController {

    private final TrainService trainService;

    @GetMapping
    public ResponseEntity<List<TrainResponse>> getAllTrains() {
        return ResponseEntity.ok(trainService.findAllTrains());
    }

    @PostMapping
    public ResponseEntity<String> createTrain(@RequestBody TrainRequest trainRequest) {
        trainService.createTrain(trainRequest);
        return new ResponseEntity<>("Train created successfully", HttpStatus.CREATED);
    }

    @PutMapping("/{trainId}/add/{routeId}")
    public ResponseEntity<String> addRoute(@PathVariable Long trainId, Long routeId) {
        boolean isAdded = trainService.addRoute(trainId, routeId);
        if (isAdded){
            return ResponseEntity.ok("Route added successfully");
        }
        return new ResponseEntity<>("Unable to add route", HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainResponse> getTrainById(@PathVariable Long id){

        return trainService.getTrainById(id).stream()
                .map(ResponseEntity::ok)
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Train", id));

    }


}
