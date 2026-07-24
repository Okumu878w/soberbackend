package com.sober.repository;

import com.sober.model.Goal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GoalRepository extends JpaRepository<Goal, String> {
    List<Goal> findByUserIdAndIsActiveTrueOrderByCreatedAtDesc(String userId);
}