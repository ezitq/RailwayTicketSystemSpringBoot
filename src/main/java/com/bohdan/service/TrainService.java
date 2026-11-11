package com.bohdan.service;

import ch.qos.logback.core.model.INamedModel;
import com.bohdan.entity.*;
import com.bohdan.entity.dto.TrainResponse;
import com.bohdan.entity.dto.request.TrainRequest;
import com.bohdan.repository.RouteRepository;
import com.bohdan.repository.TrainRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class TrainService {

    private final TrainRepository trainRepository;
    private final RouteRepository routeRepository;

    public TrainService(TrainRepository trainRepository, RouteRepository routeRepository) {
        this.trainRepository = trainRepository;
        this.routeRepository = routeRepository;
    }

    public List<TrainResponse> findAllTrains() {

        List<TrainResponse> trainResponses = new ArrayList<>();
        for (Train train : trainRepository.findAll()) {
            trainResponses.add(getTrainResponse(train));
        }

        return trainResponses;
    }

    public void createTrain(TrainRequest trainRequest) {
        Train train = new Train();
        int amountOfSeats = trainRequest.getAmountOfSeats();
        int amountOfCarriages = trainRequest.getAmountOfCarriages();

        int crNumber = 1;
        Map<ComfortType, Integer> comfortTypeIntegerMap = trainRequest.getCarriageCreationRequest().getComfortTypeIntegerMap();

        if(canCarriageBeFilled(amountOfCarriages,comfortTypeIntegerMap)) {
            for (Map.Entry<ComfortType, Integer> map : comfortTypeIntegerMap.entrySet()) {
                int excCrNum = map.getValue();
                for (int cr : fillCariages(amountOfSeats, amountOfCarriages)) {

                    Carriage carriage = new Carriage();
                    List<Seat> seats = new ArrayList<>();

                    for (int i = 1; i <= cr; i++) {
                        Seat seat = new Seat();
                        seat.setSeatNumber(i);
                        seat.setCarriage(carriage);
                        seats.add(seat);

                    }

                    carriage.setSeats(seats);
                    carriage.setCarriageNumber(crNumber++);
                    carriage.setTrain(train);
                    if (excCrNum > 0) {
                        carriage.setType(map.getKey());
                    }

                    train.addCarriage(carriage);
                }
            }
        }else {
            for (int cr : fillCariages(amountOfSeats, amountOfCarriages)) {

                Carriage carriage = new Carriage();
                List<Seat> seats = new ArrayList<>();

                for (int i = 1; i <= cr; i++) {
                    Seat seat = new Seat();
                    seat.setSeatNumber(i);
                    seat.setCarriage(carriage);
                    seats.add(seat);

                }

                carriage.setSeats(seats);
                carriage.setCarriageNumber(crNumber++);
                carriage.setTrain(train);

                train.addCarriage(carriage);
            }
        }


        train.setAmountOfSeats(amountOfSeats);
        trainRepository.save(train);


    }


    private boolean canCarriageBeFilled(int amountOfCarriages, Map<ComfortType, Integer> map) {
        int sum = 0;
        for (Integer cr : map.values()) {
            sum += cr;
        }
        return amountOfCarriages >= sum;

    }

    private int[] fillCariages(int amountOfSeats, int amountOfCarriages) {
        int[] result = new int[amountOfCarriages];
        int base = amountOfSeats / amountOfCarriages;
        int reminder = amountOfSeats % amountOfCarriages;

        for (int i = 0; i < amountOfCarriages; i++) {
            result[i] = base + (i < reminder ? 1 : 0);

        }

        return result;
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
