package com.sober.dto.response;

public class StressSummaryResponse {

    private double averageScore;
    private long resolvedCount;
    private long totalCount;

    public StressSummaryResponse(double averageScore, long resolvedCount, long totalCount) {
        this.averageScore = averageScore;
        this.resolvedCount = resolvedCount;
        this.totalCount = totalCount;
    }

    public double getAverageScore() { return averageScore; }
    public long getResolvedCount() { return resolvedCount; }
    public long getTotalCount() { return totalCount; }
}