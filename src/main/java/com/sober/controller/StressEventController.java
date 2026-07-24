package com.sober.controller;

import com.sober.dto.request.ResolveRequest;
import com.sober.dto.request.StressEventRequest;
import com.sober.dto.response.ApiResponse;
import com.sober.dto.response.StressEventResponse;
import com.sober.dto.response.StressSummaryResponse;
import com.sober.service.StressEventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stress-events")
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class StressEventController {

    private final StressEventService stressEventService;

    // No userId ever comes from the client — matches TrackingController's
    // pattern exactly. The authenticated username (JWT subject, per
    // JwtUtils.extractUsername) is the only identity source, so a client
    // can no longer read or write another user's stress data by changing
    // an ID anywhere in the request.
    private String currentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    @PostMapping
    public ResponseEntity<ApiResponse<StressEventResponse>> recordEvent(
            @RequestBody StressEventRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Stress event saved",
                stressEventService.saveOrUpdate(currentUsername(), request)));
    }

    // New — marks an event resolved once the user completes a coping tool
    // (grounding or urge surfing). Only needs the id + which method was
    // used, not the whole event resent.
    @PatchMapping("/{id}/resolve")
    public ResponseEntity<ApiResponse<StressEventResponse>> resolveEvent(
            @PathVariable String id,
            @RequestBody ResolveRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Stress event resolved",
                stressEventService.markResolved(currentUsername(), id, request.getResolutionMethod())));
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse<List<StressEventResponse>>> getMyEvents() {
        return ResponseEntity.ok(
                ApiResponse.ok(stressEventService.getForUser(currentUsername())));
    }

    @GetMapping("/me/summary")
    public ResponseEntity<ApiResponse<StressSummaryResponse>> getMySummary() {
        return ResponseEntity.ok(
                ApiResponse.ok(stressEventService.getSummary(currentUsername())));
    }
}