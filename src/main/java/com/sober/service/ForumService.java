package com.sober.service;

import com.sober.model.Comment;
import com.sober.model.ForumPost;
import com.sober.model.User;
import com.sober.repository.CommentRepository;
import com.sober.repository.ForumPostRepository;
import com.sober.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ForumService {

    private final ForumPostRepository forumPostRepository;
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;

    private User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Page<ForumPost> getPosts(int page, int size) {
        return forumPostRepository
                .findByIsActiveTrueOrderByCreatedAtDesc(PageRequest.of(page, size));
    }

    public Page<ForumPost> getPostsByCategory(
            ForumPost.PostCategory category, int page, int size) {
        return forumPostRepository
                .findByCategoryAndIsActiveTrueOrderByCreatedAtDesc(
                        category, PageRequest.of(page, size));
    }

    @Transactional
    public ForumPost createPost(String title, String content,
                                ForumPost.PostCategory category) {
        ForumPost post = ForumPost.builder()
                .title(title)
                .content(content)
                .category(category)
                .author(getCurrentUser())
                .build();
        return forumPostRepository.save(post);
    }

    @Transactional
    public Comment addComment(String postId, String content) {
        ForumPost post = forumPostRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        Comment comment = Comment.builder()
                .content(content)
                .author(getCurrentUser())
                .post(post)
                .build();
        return commentRepository.save(comment);
    }

    @Transactional
    public void likePost(String postId) {
        ForumPost post = forumPostRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        post.setLikesCount(post.getLikesCount() + 1);
        forumPostRepository.save(post);
    }

    @Transactional
    public void moderatePost(String postId, boolean active) {
        ForumPost post = forumPostRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));
        post.setActive(active);
        post.setModerated(true);
        forumPostRepository.save(post);
    }
}