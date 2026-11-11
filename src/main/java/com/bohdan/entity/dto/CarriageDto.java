package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class CarriageDto {

    private Integer carriageNumber;
    private String type;
    private List<SeatDto> seats;
}
