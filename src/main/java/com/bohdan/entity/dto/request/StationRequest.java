package com.bohdan.entity.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class StationRequest {
    private String name;
    private List<Long> routeSegmentsIds;
}
