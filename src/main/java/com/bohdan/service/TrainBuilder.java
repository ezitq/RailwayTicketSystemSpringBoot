package com.bohdan.service;

import com.bohdan.entity.Carriage;
import com.bohdan.entity.ComfortType;
import com.bohdan.entity.Seat;
import com.bohdan.entity.Train;

import java.util.Objects;

public class TrainBuilder {
    private final Train train = new Train();
    private int carriageNumber = 1;

    public TrainBuilder addCarriage(int seatCount, ComfortType type) {

        if(seatCount <= 0){
            throw new IllegalArgumentException("Seat count must be positive");
        }
        Objects.requireNonNull(type, "Comfort type must not be null");

        Carriage carriage = new Carriage();
        carriage.setCarriageNumber(carriageNumber++);
        carriage.setType(type);
        for (int i = 1; i <= seatCount; i++) {
            Seat seat = new Seat();
            seat.setCarriage(carriage);
            seat.setSeatNumber(i);
            carriage.getSeats().add(seat);
        }
        train.addCarriage(carriage);
        return this;
    }

    public TrainBuilder addCarriages(int amountOfCarriages, int seatsPerCarriage, ComfortType type) {

        for (int i = 0; i < amountOfCarriages; i++) {
            addCarriage(seatsPerCarriage, type);
        }
        return this;
    }

    public Train build() {
        return train;
    }
}
