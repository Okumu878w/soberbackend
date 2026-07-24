package com.sober.repository;

import com.sober.model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, String> {
    List<Comment> findByPostIdAndIsActiveTrueOrderByCreatedAtAsc(String postId);
}