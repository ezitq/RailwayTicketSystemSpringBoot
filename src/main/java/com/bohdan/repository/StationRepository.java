package com.bohdan.repository;

import com.bohdan.entity.Route;
import com.bohdan.entity.Station;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface StationRepository extends JpaRepository<Station,Long> {
    Optional<Station> findById(Long stationId);

    @Query("SELECT s FROM Station s WHERE s.name LIKE :name%")
    Optional<Station> searchStationByName(@Param("name") String name);
}
