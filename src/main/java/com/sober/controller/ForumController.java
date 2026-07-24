package com.sober.controller;

import com.sober.dto.request.ForumPostRequest;
import com.sober.dto.response.ApiResponse;
import com.sober.model.ForumPost;
import com.sober.service.ForumService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/forum")
@RequiredArgsConstructor
public class ForumController {

    private final ForumService forumService;

    @GetMapping("/posts")
    public ResponseEntity<ApiResponse<Page<ForumPost>>> getPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(
                ApiResponse.ok(forumService.getPosts(page, size)));
    }

    @GetMapping("/posts/category/{category}")
    public ResponseEntity<ApiResponse<Page<ForumPost>>> getByCategory(
            @PathVariable ForumPost.PostCategory category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(
                ApiResponse.ok(forumService.getPostsByCategory(category, page, size)));
    }

    @PostMapping("/posts")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<ForumPost>> createPost(
            @RequestBody ForumPostRequest request) {
        return ResponseEntity.ok(ApiResponse.ok("Post created",
                forumService.createPost(
                        request.getTitle(),
                        request.getContent(),
                        request.getCategory())));
    }

    @PostMapping("/posts/{postId}/comments")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<?>> addComment(
            @PathVariable String postId,
            @RequestBody String content) {
        return ResponseEntity.ok(ApiResponse.ok("Comment added",
                forumService.addComment(postId, content)));
    }

    @PostMapping("/posts/{postId}/like")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<ApiResponse<String>> likePost(
            @PathVariable String postId) {
        forumService.likePost(postId);
        return ResponseEntity.ok(ApiResponse.ok("Liked", null));
    }

    @PatchMapping("/posts/{postId}/moderate")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> moderatePost(
            @PathVariable String postId,
            @RequestParam boolean active) {
        forumService.moderatePost(postId, active);
        return ResponseEntity.ok(ApiResponse.ok("Post moderated", null));
    }
}