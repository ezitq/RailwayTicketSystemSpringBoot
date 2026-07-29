package com.bohdan.controller;

import com.bohdan.entity.dto.DailyMinPriceDto;
import com.bohdan.entity.dto.RouteResponseDto;
import com.bohdan.service.RoutePricingService;
import com.bohdan.service.RouteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/api/routes")
public class RouteController {

    private final RouteService routeService;
    private final RoutePricingService routePricingService;

    public RouteController(RouteService routeService, RoutePricingService routePricingService) {
        this.routeService = routeService;

        this.routePricingService = routePricingService;
    }

    @GetMapping("/search")
    public ResponseEntity<List<RouteResponseDto>> findRoutes(@RequestParam(name = "departId", required = false) Integer departureStationId,
                                                             @RequestParam(name = "arrivalId", required = false) Integer arrivalStationId,
                                                             @RequestParam(name = "weekDay", required = false) String weekDay) {

        if (weekDay == null || weekDay.isBlank()) {
            return ResponseEntity.badRequest().build(); // 400, не 500
        }

        List<RouteResponseDto> routes = routeService.findRouteByStations(departureStationId,
                        arrivalStationId).stream()
                .filter(route -> route
                        .weekDay()
                        .toString()
                        .equalsIgnoreCase(weekDay))
                .toList();

        return ResponseEntity.ok(routes);
    }

    @GetMapping("/price/low/")
    public ResponseEntity<List<DailyMinPriceDto>> getDailyMinPrice(@RequestParam Long departId,
                                                             @RequestParam Long arrivalId) {

        return ResponseEntity.ok(routePricingService.getWeeklyMinPrices(departId,arrivalId));
    }


}