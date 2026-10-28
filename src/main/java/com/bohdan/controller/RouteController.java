package com.bohdan.controller;

import com.bohdan.entity.dto.RouteResponse;
import com.bohdan.entity.dto.request.RouteRequest;
import com.bohdan.service.RouteService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/routes")
//"/api/routes/price/low/""
@RequiredArgsConstructor
public class RouteController {

    @Autowired
    private final RouteService routeService;

    @GetMapping
    public ResponseEntity<List<RouteResponse>> getAllRoute() {
        return ResponseEntity.ok(routeService.getAllRoute());
    }

    @PostMapping
    public String createRoute(@RequestBody RouteRequest request) {
        routeService.createRoute(request);
        return "Route created successfully";
    }

    @GetMapping("/{id}")
    public ResponseEntity<RouteResponse> getRouteById(@PathVariable Long id) {
        return ResponseEntity.ok(routeService.getRouteById(id));
    }

}