package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class RouteDto {

    private String name;
    private TrainDto train;
    private List<RouteSegmentDto> segments;
    private String dayOfTheWeek;
}
