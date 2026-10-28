package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class StationDto {

    private String name;
    private List<RouteSegmentDto> routeSegments;

}
