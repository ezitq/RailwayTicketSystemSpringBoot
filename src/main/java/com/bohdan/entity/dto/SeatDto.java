package com.bohdan.entity.dto;

import lombok.Data;

@Data
public class SeatDto {

    private Integer seatNumber;
    private String type;
    private Long carriageId;
}
