package com.bohdan.entity.dto;

import lombok.Data;

import java.time.DayOfWeek;
import java.util.ArrayList;
import java.util.List;

@Data
public class RouteResponse {

    private Long id;
    private String name;
    private Long trainId;
    private List<RouteSegmentResponse> segments  = new ArrayList<>();
    private DayOfWeek dayOfWeek;

    public void addSegment(RouteSegmentResponse segment){
        segments.add(segment);
    }
}

