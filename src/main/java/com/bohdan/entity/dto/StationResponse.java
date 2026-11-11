package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class StationResponse {

    private Long id;
    private String name;
    private List<Long> routeSegmentsIds;
}
