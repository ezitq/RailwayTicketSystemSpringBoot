package com.bohdan.entity.dto;

import java.math.BigDecimal;
import java.time.LocalTime;

/**
 * @param routeId       До якого загального маршруту належить
 * @param stationId     Станція А
 * @param sequenceOrder Порядковий номер (1, 2, 3...)
 * @param arrivalTime   Час у дорозі на цьому відрізку
 * @param basePrice     Базова в
 */
public record RouteSegmentDto(Long id, int routeId, int stationId, int sequenceOrder, LocalTime arrivalTime,
                              LocalTime departureTime, BigDecimal basePrice) {

}
