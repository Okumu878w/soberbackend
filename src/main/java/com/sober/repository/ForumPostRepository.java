package com.sober.repository;

import com.sober.model.ForumPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ForumPostRepository extends JpaRepository<ForumPost, String> {
    Page<ForumPost> findByIsActiveTrueOrderByCreatedAtDesc(Pageable pageable);
    Page<ForumPost> findByCategoryAndIsActiveTrueOrderByCreatedAtDesc(
            ForumPost.PostCategory category, Pageable pageable);
    List<ForumPost> findByAuthorIdAndIsActiveTrueOrderByCreatedAtDesc(String authorId);
}