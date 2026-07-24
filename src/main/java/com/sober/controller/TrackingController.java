package com.sober.controller;

import com.sober.dto.request.SobrietyCheckRequest;
import com.sober.dto.request.TrackingRequest;
import com.sober.dto.response.ApiResponse;
import com.sober.model.Goal;
import com.sober.model.TrackingLog;
import com.sober.service.TrackingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tracking")
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class TrackingController {

    private final TrackingService trackingService;

    @PostMapping("/log")
    public ResponseEntity<ApiResponse<TrackingLog>> logToday(
            @RequestBody TrackingRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Log saved",
                trackingService.logToday(
                        request.getDrinksConsumed(),
                        request.getMood(),
                        request.getNotes())));
    }

    @PostMapping("/sobriety-check")
    public ResponseEntity<ApiResponse<TrackingLog>> logSobrietyCheck(
            @RequestBody SobrietyCheckRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Sobriety check saved",
                trackingService.logSobrietyCheck(
                        request.getScore(),
                        request.getReactionTimeMs(),
                        request.getAccuracy(),
                        request.isBaseline())));
    }

    @GetMapping("/logs")
    public ResponseEntity<ApiResponse<List<TrackingLog>>> getMyLogs() {
        return ResponseEntity.ok(
                ApiResponse.ok(trackingService.getMyLogs()));
    }

    @GetMapping("/stats")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getStats() {
        return ResponseEntity.ok(ApiResponse.ok(
                Map.of("totalAlcoholFreeDays",
                        trackingService.getTotalAlcoholFreeDays())));
    }

    @PostMapping("/goals")
    public ResponseEntity<ApiResponse<Goal>> createGoal(
            @RequestBody Goal goal) {
        return ResponseEntity.ok(ApiResponse.ok("Goal created",
                trackingService.createGoal(goal)));
    }

    @GetMapping("/goals")
    public ResponseEntity<ApiResponse<List<Goal>>> getMyGoals() {
        return ResponseEntity.ok(
                ApiResponse.ok(trackingService.getMyGoals()));
    }

    @PatchMapping("/goals/{goalId}/complete")
    public ResponseEntity<ApiResponse<Goal>> markGoalComplete(
            @PathVariable String goalId) {
        return ResponseEntity.ok(ApiResponse.ok("Goal completed",
                trackingService.markGoalComplete(goalId)));
    }
}