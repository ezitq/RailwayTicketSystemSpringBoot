package com.bohdan.repository;

import com.bohdan.entity.Route;
import com.bohdan.entity.Train;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TrainRepository extends JpaRepository<Train,Long> {
    Optional<Train> findById(Long trainId);
}
