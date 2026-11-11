package com.bohdan.entity.dto.request;

import com.bohdan.entity.ComfortType;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class CarriageCreationRequest {

    Map<ComfortType, Integer> comfortTypeIntegerMap = new HashMap<>();
}
