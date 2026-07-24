package com.sober.dto.request;

import lombok.Data;

@Data
public class SobrietyCheckRequest {
    private Integer score;
    private Long reactionTimeMs;
    private Integer accuracy;
    private boolean isBaseline;
}