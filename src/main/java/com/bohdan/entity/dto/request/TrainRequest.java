package com.bohdan.entity.dto.request;

import lombok.Data;


@Data
public class TrainRequest {

    private final Integer amountOfSeats;
    private final CarriageCreationRequest carriageCreationRequest;
    private final Integer amountOfCarriages;

}
