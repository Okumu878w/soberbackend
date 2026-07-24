package com.sober.controller;

import com.sober.dto.response.ApiResponse;
import com.sober.model.Resource;
import com.sober.repository.ResourceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/resources")
@RequiredArgsConstructor
public class ResourceController {

    private final ResourceRepository resourceRepository;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<Resource>>> getResources(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.ok(
                resourceRepository.findByIsActiveTrueOrderByCreatedAtDesc(
                        PageRequest.of(page, size))));
    }

    @GetMapping("/type/{type}")
    public ResponseEntity<ApiResponse<Page<Resource>>> getByType(
            @PathVariable Resource.ResourceType type,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(ApiResponse.ok(
                resourceRepository
                        .findByResourceTypeAndIsActiveTrueOrderByCreatedAtDesc(
                                type, PageRequest.of(page, size))));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Resource>> createResource(
            @RequestBody Resource resource) {
        return ResponseEntity.ok(ApiResponse.ok("Resource created",
                resourceRepository.save(resource)));
    }
}