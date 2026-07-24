package com.sober.model;

import jakarta.persistence.*;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "stress_events")
public class StressEvent {

    @Id
    @Column(length = 36)
    private String id = UUID.randomUUID().toString();

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private Instant timestamp = Instant.now();

    // "manual" or "camera_hrv"
    @Column(nullable = false)
    private String source;

    @Column(nullable = false)
    private Integer stressScore;

    private String triggerContext;

    // "low" | "medium" | "high"
    private String responseTier;

    private String resolutionMethod;

    @Column(nullable = false)
    private Boolean resolved = false;

    public StressEvent() {
    }

    // Getters and setters

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public Instant getTimestamp() { return timestamp; }
    public void setTimestamp(Instant timestamp) { this.timestamp = timestamp; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public Integer getStressScore() { return stressScore; }
    public void setStressScore(Integer stressScore) { this.stressScore = stressScore; }

    public String getTriggerContext() { return triggerContext; }
    public void setTriggerContext(String triggerContext) { this.triggerContext = triggerContext; }

    public String getResponseTier() { return responseTier; }
    public void setResponseTier(String responseTier) { this.responseTier = responseTier; }

    public String getResolutionMethod() { return resolutionMethod; }
    public void setResolutionMethod(String resolutionMethod) { this.resolutionMethod = resolutionMethod; }

    public Boolean getResolved() { return resolved; }
    public void setResolved(Boolean resolved) { this.resolved = resolved; }
}