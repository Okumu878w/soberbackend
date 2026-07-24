package com.sober.dto.request;

import lombok.Data;

@Data
public class TrackingRequest {
    private int drinksConsumed;
    private String mood;
    private String notes;
}