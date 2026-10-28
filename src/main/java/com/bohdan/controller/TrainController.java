package com.bohdan.controller;

import com.bohdan.entity.dto.TrainResponse;
import com.bohdan.service.TrainService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RequestMapping("/api/train")
@RequiredArgsConstructor
@RestController
public class TrainController {

   private final TrainService trainService;

    @GetMapping()
    public ResponseEntity<List<TrainResponse>> getAllTrains() {
       return ResponseEntity.ok(trainService.findAllTrains());
    }

}
