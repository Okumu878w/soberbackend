package com.sober.controller;

import com.sober.dto.response.ApiResponse;
import com.sober.model.User;
import com.sober.model.VirtualSupportGroup;
import com.sober.repository.UserRepository;
import com.sober.repository.VirtualSupportGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/virtual-groups")
@RequiredArgsConstructor
@PreAuthorize("isAuthenticated()")
public class VirtualGroupController {

    private final VirtualSupportGroupRepository groupRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<VirtualSupportGroup>>> getGroups() {
        return ResponseEntity.ok(ApiResponse.ok(
                groupRepository
                        .findByIsActiveTrueAndScheduledTimeAfterOrderByScheduledTimeAsc(
                                LocalDateTime.now())));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VirtualSupportGroup>> createGroup(
            @RequestBody VirtualSupportGroup group) {
        group.setHost(getCurrentUser());
        return ResponseEntity.ok(ApiResponse.ok("Group created",
                groupRepository.save(group)));
    }

    @PostMapping("/{groupId}/join")
    public ResponseEntity<ApiResponse<String>> joinGroup(
            @PathVariable String groupId) {
        VirtualSupportGroup group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));
        group.getMembers().add(getCurrentUser());
        groupRepository.save(group);
        return ResponseEntity.ok(ApiResponse.ok("Joined successfully", null));
    }

    @DeleteMapping("/{groupId}/leave")
    public ResponseEntity<ApiResponse<String>> leaveGroup(
            @PathVariable String groupId) {
        VirtualSupportGroup group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));
        group.getMembers().remove(getCurrentUser());
        groupRepository.save(group);
        return ResponseEntity.ok(ApiResponse.ok("Left group", null));
    }

    @GetMapping("/my-groups")
    public ResponseEntity<ApiResponse<List<VirtualSupportGroup>>> getMyGroups() {
        return ResponseEntity.ok(ApiResponse.ok(
                groupRepository.findGroupsByMember(getCurrentUser().getId())));
    }
}