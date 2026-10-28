package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class CarriageResponse {

    private Long id;
    private Integer carriageNumber;
    private String type;
    private Long trainId;
    private List<SeatDto> seats;
}
