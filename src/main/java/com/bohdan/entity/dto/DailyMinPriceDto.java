package com.bohdan.entity.dto;

import java.math.BigDecimal;
import java.time.DayOfWeek;

public record DailyMinPriceDto(BigDecimal price, DayOfWeek dayOfWeek) {
}
