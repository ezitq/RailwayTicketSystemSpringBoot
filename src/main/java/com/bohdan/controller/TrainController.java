package com.bohdan.controller;

import com.bohdan.entity.dto.TrainResponse;
import com.bohdan.entity.dto.request.TrainRequest;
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

}
