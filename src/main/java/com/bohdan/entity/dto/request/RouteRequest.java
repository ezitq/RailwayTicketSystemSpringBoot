package com.bohdan.entity.dto.request;

import com.bohdan.entity.dto.RouteSegmentDto;
import lombok.Data;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

@Data
public class RouteRequest {
    private String name;
    private Long trainId;
    private List<RouteSegmentDto> segments = new ArrayList<>();
    private DayOfWeek dayOfTheWeek; 
}
