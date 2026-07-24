package com.sober.dto.request;

public class ResolveRequest {

    private String resolutionMethod; // e.g. "grounding" or "urge_surfing"

    public String getResolutionMethod() { return resolutionMethod; }
    public void setResolutionMethod(String resolutionMethod) { this.resolutionMethod = resolutionMethod; }
}