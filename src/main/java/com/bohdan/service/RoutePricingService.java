package com.bohdan.service;

import com.bohdan.entity.dto.DailyMinPriceDto;
import com.bohdan.repository.RouteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.DayOfWeek;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class RoutePricingService {

    private final RouteRepository routeRepository;

    public RoutePricingService(RouteRepository routeRepository) {
        this.routeRepository = routeRepository;
    }

    /**
     * Повертає список мінімальних цін для всіх 7 днів тижня.
     * Якщо для якогось дня рейсів немає, ціна буде null.
     */
    public List<DailyMinPriceDto> getWeeklyMinPrices(Long fromStationId, Long toStationId) {
        // 1. Отримуємо реальні дані з БД (тут може бути від 0 до 7 елементів)
        List<DailyMinPriceDto> dbResults = routeRepository.findMinPricesForWeek(fromStationId, toStationId);

        // 2. Мапимо результат у Map<DayOfWeek, BigDecimal> для пошуку за O(1)
        Map<DayOfWeek, BigDecimal> priceByDayMap = dbResults.stream()
                .collect(Collectors.toMap(
                        DailyMinPriceDto::dayOfWeek,
                        DailyMinPriceDto::price
                ));

        // 3. Проходимо через усі стандартні дні тижня (Пн -> Нд) і заповнюємо пропуски
        return Arrays.stream(DayOfWeek.values())
                .map(day -> new DailyMinPriceDto(priceByDayMap.get(day), day))
                .toList(); // Використовуємо .toList() із Java 16+
    }
}