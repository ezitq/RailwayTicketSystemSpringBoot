package com.bohdan.repository;

import com.bohdan.entity.Route;
import com.bohdan.entity.Station;
import com.bohdan.entity.dto.DailyMinPriceDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RouteRepository extends JpaRepository<Route,Integer> {



    @Query("""
        SELECT DISTINCT r FROM Route r
        JOIN r.segments dep
        JOIN r.segments arr
        WHERE dep.station.id = :from
          AND arr.station.id = :to
          AND dep.sequenceOrder < arr.sequenceOrder
        """)
    List<Route> findRoutesBetweenStations  (
            @Param("from") long from,
            @Param("to") long to
    );

    @Query("""
        SELECT new com.bohdan.entity.dto.DailyMinPriceDto(
            MIN(routeTotal.totalPrice),
            routeTotal.dayOfWeek
        )
        FROM (
            SELECT r.dayOfTheWeek AS dayOfWeek, SUM(seg.basePrice) AS totalPrice
            FROM Route r
            JOIN r.segments dep
            JOIN r.segments arr
            JOIN r.segments seg
            WHERE dep.station.id = :fromStationId
              AND arr.station.id = :toStationId
              AND dep.sequenceOrder < arr.sequenceOrder
              AND seg.sequenceOrder >= dep.sequenceOrder
              AND seg.sequenceOrder < arr.sequenceOrder
            GROUP BY r.id, r.dayOfTheWeek
        ) AS routeTotal
        GROUP BY routeTotal.dayOfWeek
        """)
    List<DailyMinPriceDto> findMinPricesForWeek(
            @Param("fromStationId") Long fromStationId,
            @Param("toStationId") Long toStationId
    );




}
