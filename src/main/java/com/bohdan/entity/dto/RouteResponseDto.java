package com.bohdan.entity.dto;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 * @param trainName Назва маршруту/поїзда (напр. "Львів-Одеса")
 * @param duration  Будемо вираховувати на бекенді
 * @param classType Можна захардкодити або брати з поїзда
 */
public record RouteResponseDto(int routeId, String trainName, String departureStation, LocalTime departureTime,
                               String arrivalStation, LocalTime arrivalTime, String duration, String classType,
                               int availableSeats, BigDecimal price, DayOfWeek weekDay) {
    // Конструктор, геттери
}