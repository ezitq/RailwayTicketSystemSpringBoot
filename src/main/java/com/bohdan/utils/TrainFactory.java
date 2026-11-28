package com.bohdan.utils;

import com.bohdan.entity.ComfortType;
import com.bohdan.entity.Train;
import com.bohdan.entity.dto.request.TrainRequest;
import com.bohdan.service.TrainBuilder;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class TrainFactory {

    public @NonNull Train getTrain(TrainRequest request) {

        validate(request);

        // типи по вагонах: спочатку із запиту, решта ECO
        List<ComfortType> types = fillTypes(request);

        int[] seatsPerCarriage = fillCarriages(request);

        int seats = request.getAmountOfSeats();
        int carriages = request.getAmountOfCarriages();
        TrainBuilder builder = new TrainBuilder();
        for (int i = 0; i < carriages; i++) {
            builder.addCarriage(seatsPerCarriage[i], types.get(i));
        }

        Train train = builder.build();
        train.setAmountOfSeats(seats);
        return train;
    }

    private @NonNull List<ComfortType> fillTypes(TrainRequest request) {
        List<ComfortType> types = new ArrayList<>();
        final int carriages = request.getAmountOfCarriages();
        final Map<ComfortType, Integer> comfortMap = request
                .getCarriageCreationRequest()
                .getComfortTypeIntegerMap();

        if (canCarriageBeFilled(carriages, comfortMap)) {
            comfortMap.forEach((type, count) -> {

                for (int i = 0; i < count; i++) {
                    types.add(type);
                }

            });
        }

        while (types.size() < carriages) {
            types.add(ComfortType.ECO);
        }

        return types;
    }

    private static void validate(TrainRequest request) {
        if (request == null || request.getCarriageCreationRequest() == null) {
            throw new IllegalArgumentException("Request and carriage creation request must not be null");
        }

        if (request.getAmountOfCarriages() == null || request.getAmountOfSeats() == null) {
            throw new IllegalArgumentException("Amount of seats and carriages must not be null");
        }

        if (request.getAmountOfCarriages() <= 0 || request.getAmountOfSeats() <= 0) {
            throw new IllegalArgumentException("Amount of seats and carriages must be positive");
        }

        if (request.getAmountOfSeats() < request.getAmountOfCarriages()) {
            throw new IllegalArgumentException("Amount of seats cannot be less than amount of carriages");
        }

        if (request.getCarriageCreationRequest().getComfortTypeIntegerMap() == null) {
            throw new IllegalArgumentException("ComfortTypeIntegerMap cannot be null");

        }
        request.getCarriageCreationRequest().getComfortTypeIntegerMap().forEach((type, count) -> {
            if (type == null) {
                throw new IllegalArgumentException("ComfortType must not be null");
            }
            if (count == null || count < 0) {
                throw new IllegalArgumentException("Carriage count for comfort type must not be null or negative");
            }

        });

    }

    private static boolean canCarriageBeFilled(int amountOfCarriages, Map<ComfortType, Integer> map) {
        int sum = 0;
        for (Integer cr : map.values()) {
            sum += cr;
        }
        return amountOfCarriages >= sum;

    }

    private int[] fillCarriages(TrainRequest request) {

        int carriages = request.getAmountOfCarriages();
        int seats = request.getAmountOfSeats();
        int[] result = new int[carriages];
        int base = seats / carriages;
        int reminder = seats % carriages;

        for (int i = 0; i < carriages; i++) {
            result[i] = base + (i < reminder ? 1 : 0);

        }

        return result;
    }
}
