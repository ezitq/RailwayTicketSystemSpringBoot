package com.bohdan.entity.dto.request;

import lombok.Data;


@Data
public class TrainRequest {

    private Integer amountOfSeats;
    private CarriageCreationRequest carriageCreationRequest;
    private Integer amountOfCarriages;

}
