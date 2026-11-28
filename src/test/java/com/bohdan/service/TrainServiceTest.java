package com.bohdan.service;

import com.bohdan.entity.ComfortType;
import com.bohdan.entity.Train;
import com.bohdan.entity.dto.TrainResponse;
import com.bohdan.entity.dto.request.CarriageCreationRequest;
import com.bohdan.entity.dto.request.TrainRequest;
import com.bohdan.repository.RouteRepository;
import com.bohdan.repository.TrainRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("TrainService Unit Tests")
class TrainServiceTest {

    @Mock
    private TrainRepository trainRepository;
    @Mock
    private RouteRepository routeRepository;

    @InjectMocks
    private TrainService trainService;

    @Nested
    @DisplayName("Create Train Tests")
    class CreateTrainTests {

        @Test
        @DisplayName("Should create Train successfully when valid request")
        void shouldCreateTrainSuccessfully() {
            // Given
            Map<ComfortType, Integer> comfortMap = Map.of(ComfortType.SUPER_COMFORT, 1);
            CarriageCreationRequest carriageRequest = new CarriageCreationRequest(comfortMap);
            TrainRequest request = new TrainRequest(120, carriageRequest, 4);

            ArgumentCaptor<Train> trainCaptor = ArgumentCaptor.forClass(Train.class);
            when(trainRepository.save(any(Train.class)))
                    .thenAnswer(invocation -> invocation.getArgument(0));

            // When
            Train savedTrain = trainService.createTrain(request);

            // Then
            assertNotNull(savedTrain);
            verify(trainRepository, times(1)).save(trainCaptor.capture());

            Train capturedTrain = trainCaptor.getValue();
            assertEquals(savedTrain, capturedTrain);
            assertEquals(120, capturedTrain.getAmountOfSeats());
        }
        @Test
        @DisplayName("Should not interact with repository when request is null")
        void shouldThrowWhenRequestIsNull() {
            // When & Then
            assertThrows(IllegalArgumentException.class, () -> trainService.createTrain(null));
            verifyNoInteractions(trainRepository);
        }

        @Test
        @DisplayName("Should not create train when request has invalid arguments")
        void shouldNotCreateTrainWhenArgumentsAreInvalid() {
            // Given
            TrainRequest invalidRequest = new TrainRequest(0, new CarriageCreationRequest(Map.of()), -1);

            // When & Then
            assertThrows(IllegalArgumentException.class, () -> trainService.createTrain(invalidRequest));
            verifyNoInteractions(trainRepository);
        }

        @ParameterizedTest(name = "seats={0}, carriages={1} -> throws IllegalArgumentException")
        @CsvSource({
                "0, 3",
                "10, 0",
                "-5, 3",
                "10, -2",
                "2, 5"
        })
        @DisplayName("Should not create train when seats or carriages are invalid")
        void shouldThrowWhenSeatsOrCarriagesAreInvalid(int seats, int carriages) {
            // Given
            TrainRequest request = new TrainRequest(
                    seats,
                    new CarriageCreationRequest(Map.of()),
                    carriages

            );

            // When & Then
            assertThrows(
                    IllegalArgumentException.class,
                    () -> trainService.createTrain(request)
            );
            verifyNoInteractions(trainRepository);
        }

        @Test
        @DisplayName("Should not create train when comfort map has negative count")
        void shouldThrowWhenComfortCountIsNegative() {
            // Given
            Map<ComfortType, Integer> comfortMap = Map.of(ComfortType.COMFORT, -1);
            TrainRequest request = new TrainRequest(
                    100,
                    new CarriageCreationRequest(comfortMap),
                    4

            );

            // When & Then
            assertThrows(
                    IllegalArgumentException.class,
                    () -> trainService.createTrain(request)
            );
            verifyNoInteractions(trainRepository);
        }
    }

}