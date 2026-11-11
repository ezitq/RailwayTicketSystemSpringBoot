package com.bohdan.entity.dto;

import lombok.Data;

import java.util.List;

@Data
public class TrainResponse {

    private Long id;
    private Integer amountOfSeats;
    private Integer number;
    private String type;

}
