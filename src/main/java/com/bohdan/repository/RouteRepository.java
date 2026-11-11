package com.bohdan.repository;

import com.bohdan.entity.Route;
import com.bohdan.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RouteRepository extends JpaRepository<Route, Long> {

    @Query("""
    SELECT DISTINCT r
    FROM Route r
    JOIN RouteSegment fromSeg ON fromSeg.route = r
    JOIN RouteSegment toSeg   ON toSeg.route = r
    WHERE fromSeg.station.id = :fromId
      AND toSeg.station.id   = :toId
      AND fromSeg.sequenceOrder < toSeg.sequenceOrder
""")
    List<Route> findRoutes(@Param("fromId") Long fromId,
                           @Param("toId") Long toId);

}
