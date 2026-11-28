package com.bohdan.service;

import com.bohdan.entity.*;
import com.bohdan.entity.dto.TrainResponse;
import com.bohdan.entity.dto.request.TrainRequest;
import com.bohdan.repository.RouteRepository;
import com.bohdan.repository.TrainRepository;
import com.bohdan.utils.TrainFactory;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TrainService {

    private final TrainRepository trainRepository;
    private final RouteRepository routeRepository;
    private final TrainFactory trainFactory;

    public List<TrainResponse> findAllTrains() {

        List<TrainResponse> trainResponses = new ArrayList<>();
        for (Train train : trainRepository.findAll()) {
            trainResponses.add(getTrainResponse(train));
        }

        return trainResponses;
    }

    @Transactional
    public Train createTrain(TrainRequest request) {
        return trainRepository.save(trainFactory.getTrain(request));
    }

    private static TrainResponse getTrainResponse(Train train) {
        TrainResponse trainResponse = new TrainResponse();
        trainResponse.setAmountOfSeats(train.getAmountOfSeats());
        trainResponse.setId(train.getId());
        trainResponse.setNumber(train.getNumber());
        return trainResponse;
    }

    public boolean addRoute(Long trainId, Long routeId) {

        Route route = routeRepository.findById(routeId).orElse(null);
        if (route == null) return false;

        Train train = trainRepository.findById(trainId).orElse(null);
        if (train == null) return false;

        train.setRoute(route);
        return true;
    }

    public Optional<TrainResponse> getTrainById(Long id) {

        Train train = trainRepository.findById(id).orElse(null);

        if (train == null) {
            return Optional.empty();
        }

        return Optional.of(getTrainResponse(train));

    }
}
