package com.bohdan.service;

import com.bohdan.entity.dto.request.TrainRequest;
import com.bohdan.entity.*;
import com.bohdan.entity.dto.*;
import com.bohdan.repository.TrainRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TrainService {

    private final TrainRepository trainRepository;

    public TrainService(TrainRepository trainRepository) {
        this.trainRepository = trainRepository;
    }

    public List<TrainResponse> findAllTrains() {

        List<TrainResponse> trainResponses = new ArrayList<>();
        for (Train train : trainRepository.findAll()) {
            trainResponses.add(getTrainResponse(train));
        }

        return trainResponses;
    }

    public void createTrain(TrainRequest trainRequest){
        Train train = new Train();
        int amountOfSeats = trainRequest.getAmountOfSeats();
        int amountOfCarriages = trainRequest.getAmountOfCarriages();

        int crNumber = 1;
        for(int cr : fillCariages(amountOfSeats, amountOfCarriages)){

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

        train.setAmountOfSeats(amountOfSeats);
        trainRepository.save(train);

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
        trainResponse.setType(train.getType().toString());
        List<Long> routeIds = new ArrayList<>();
        for (Route route : train.getRoutes()) {
            routeIds.add(route.getId());
        }
        trainResponse.setRoutesIds(routeIds);
        List<Long> carriageIds = new ArrayList<>();
        for (Carriage carriage : train.getCarriages()) {
            carriageIds.add(carriage.getId());
        }
        trainResponse.setCarriagesIds(carriageIds);
        return trainResponse;
    }

}
