package com.bohdan.entity.dto.request;

import com.bohdan.entity.ComfortType;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class CarriageCreationRequest {

    private final Map<ComfortType, Integer> comfortTypeIntegerMap;
}
