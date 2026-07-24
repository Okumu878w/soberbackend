package com.sober.dto.request;

public class StressEventRequest {

    // NOTE: no userId here — the authenticated user is resolved server-side
    // from the JWT (see StressEventController.currentUsername()), the same
    // way TrackingController never accepts a userId from the client either.

    private String id;
    private long timestamp; // epoch millis, matches the Android DTO
    private String source;
    private int stressScore;
    private String triggerContext;
    private String responseTier;
    private String resolutionMethod;
    private boolean resolved;

    // Getters and setters

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public int getStressScore() { return stressScore; }
    public void setStressScore(int stressScore) { this.stressScore = stressScore; }

    public String getTriggerContext() { return triggerContext; }
    public void setTriggerContext(String triggerContext) { this.triggerContext = triggerContext; }

    public String getResponseTier() { return responseTier; }
    public void setResponseTier(String responseTier) { this.responseTier = responseTier; }

    public String getResolutionMethod() { return resolutionMethod; }
    public void setResolutionMethod(String resolutionMethod) { this.resolutionMethod = resolutionMethod; }

    public boolean isResolved() { return resolved; }
    public void setResolved(boolean resolved) { this.resolved = resolved; }
}