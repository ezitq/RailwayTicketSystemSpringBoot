package com.bohdan.entity.dto.request;

import lombok.Data;


@Data
public class TrainRequest {

    private Integer amountOfSeats;
    private String type;
    private Integer amountOfCarriages;

}
