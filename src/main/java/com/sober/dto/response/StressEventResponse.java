package com.sober.dto.response;

import com.sober.model.StressEvent;

public class StressEventResponse {

    private String id;
    private String userId;
    private long timestamp;
    private String source;
    private int stressScore;
    private String triggerContext;
    private String responseTier;
    private String resolutionMethod;
    private boolean resolved;

    // Kept as a dedicated DTO (rather than returning the StressEvent entity
    // directly, the way TrackingController returns TrackingLog/Goal) because
    // Spring's default Jackson config serializes Instant as an ISO-8601
    // string, not epoch millis — this keeps the wire format matching what
    // the Android StressEventDto expects (a Long).
    public static StressEventResponse fromEntity(StressEvent e) {
        StressEventResponse r = new StressEventResponse();
        r.id = e.getId();
        r.userId = e.getUserId();
        r.timestamp = e.getTimestamp().toEpochMilli();
        r.source = e.getSource();
        r.stressScore = e.getStressScore();
        r.triggerContext = e.getTriggerContext();
        r.responseTier = e.getResponseTier();
        r.resolutionMethod = e.getResolutionMethod();
        r.resolved = e.getResolved();
        return r;
    }

    // Getters and setters

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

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