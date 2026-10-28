package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class TrainDto {

    private Integer amountOfSeats;
    private String type;
    private List<CarriageDto> carriages;
    private List<RouteDto> routes;

}
