package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class TrainResponse {

    private Long id;
    private Integer amountOfSeats;
    private String type;
    private List<Long> carriagesIds;
    private List<Long> routesIds;
}
