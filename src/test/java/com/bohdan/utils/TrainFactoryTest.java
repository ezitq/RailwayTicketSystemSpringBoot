package com.bohdan.utils;

import com.bohdan.entity.ComfortType;
import com.bohdan.entity.Train;
import com.bohdan.entity.dto.request.CarriageCreationRequest;
import com.bohdan.entity.dto.request.TrainRequest;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class TrainFactoryTest {

    private TrainFactory trainFactory = new TrainFactory();

    @Test
    void shouldCreateTrain() {
        // Given
        TrainRequest request = new TrainRequest(350,
                new CarriageCreationRequest(Map.of(ComfortType.SUPER_COMFORT, 1)), 20);

        // When
        Train train = trainFactory.getTrain(request);

        // Then
        assertNotNull(train);
        assertEquals(350, train.getAmountOfSeats());
        assertEquals(20, train.getCarriages().size());

        long superComfortCount = train.getCarriages().stream()
                .filter(carriage -> carriage.getType() == ComfortType.SUPER_COMFORT)
                .count();
        long ecoCount = train.getCarriages().stream()
                .filter(carriage -> carriage.getType() == ComfortType.ECO)
                .count();

        int totalSeatsInCarriages = train.getCarriages().stream()
                .mapToInt(carriage -> carriage.getSeats().size())
                .sum();

        assertEquals(1, superComfortCount);
        assertEquals(19, ecoCount);
        assertEquals(350, totalSeatsInCarriages);
    }

    @Test
    void shouldNotCreateTrain_WhenMapIsNull() {
        //Given
        TrainRequest request = new TrainRequest(350,
                new CarriageCreationRequest(null), 20);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }

    @Test
    void shouldNotCreateTrain_WhenCarriageCreationRequestIsNull() {
        //Given
        TrainRequest request = new TrainRequest(350,
                null, 20);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }

    @Test
    void shouldNotCreateTrain_WhenSeatsIsNull() {
        //Given
        TrainRequest request = new TrainRequest(null,
                new CarriageCreationRequest(Map.of()), 20);

        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));

    }

    @Test
    void shouldNotCreateTrain_WhenCarriagesIsNull() {
        //Given
        TrainRequest request = new TrainRequest(300,
                new CarriageCreationRequest(Map.of()), null);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }

    @Test
    void shouldNotCreateTrain_WhenSeatsIsNegative() {
        //Given
        TrainRequest request = new TrainRequest(-20,
                new CarriageCreationRequest(Map.of()), 10);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }

    @Test
    void shouldNotCreateTrain_WhenCarriagesIsNegative() {
        //Given
        TrainRequest request = new TrainRequest(200,
                new CarriageCreationRequest(Map.of()), -10);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }


    @Test
    void shouldNotCreateTrain_WhenCarriagesMoreThanSeats() {
        //Given
        TrainRequest request = new TrainRequest(200,
                new CarriageCreationRequest(Map.of()), 500);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }

    @Test
    void shouldNotCreateTrain_WhenSeatsAreZero() {
        //Given
        TrainRequest request = new TrainRequest(0,
                new CarriageCreationRequest(Map.of()), 500);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }

    @Test
    void shouldNotCreateTrain_WhenCarriagesAreZero() {
        //Given
        TrainRequest request = new TrainRequest(200,
                new CarriageCreationRequest(Map.of()), 0);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }

    @Test
    void shouldNotCreateTrain_WhenCarriagesAndSeatsAreZero() {
        //Given
        TrainRequest request = new TrainRequest(0,
                new CarriageCreationRequest(Map.of()), 0);
        //Then
        assertThrows(IllegalArgumentException.class, () -> trainFactory.getTrain(request));
    }


}