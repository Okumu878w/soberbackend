package com.sober.controller;

import com.sober.dto.response.ApiResponse;
import com.sober.model.Event;
import com.sober.service.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<Event>>> getUpcomingEvents() {
        return ResponseEntity.ok(
                ApiResponse.ok(eventService.getUpcomingEvents()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Event>> getEvent(
            @PathVariable String id) {
        return ResponseEntity.ok(
                ApiResponse.ok(eventService.getEventById(id)));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<ApiResponse<List<Event>>> getByType(
            @PathVariable Event.EventType type) {
        return ResponseEntity.ok(
                ApiResponse.ok(eventService.getEventsByType(type)));
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<Event>> createEvent(
            @RequestBody Event event) {
        return ResponseEntity.ok(
                ApiResponse.ok("Event created", eventService.createEvent(event)));
    }

    @PostMapping("/{id}/rsvp")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<String>> rsvp(
            @PathVariable String id) {
        return ResponseEntity.ok(
                ApiResponse.ok(eventService.rsvpEvent(id)));
    }

    @DeleteMapping("/{id}/rsvp")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<String>> cancelRsvp(
            @PathVariable String id) {
        return ResponseEntity.ok(
                ApiResponse.ok(eventService.cancelRsvp(id)));
    }

    @GetMapping("/my-rsvps")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<List<Event>>> getMyRsvps() {
        return ResponseEntity.ok(
                ApiResponse.ok(eventService.getMyRsvps()));
    }
}