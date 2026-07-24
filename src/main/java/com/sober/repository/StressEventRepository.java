package com.sober.repository;

import com.sober.model.StressEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface StressEventRepository extends JpaRepository<StressEvent, String> {

    List<StressEvent> findByUserIdOrderByTimestampDesc(String userId);

    @Query("SELECT AVG(e.stressScore) FROM StressEvent e WHERE e.userId = :userId AND e.timestamp >= :since")
    Double findAverageScoreSince(@Param("userId") String userId, @Param("since") Instant since);

    long countByUserIdAndResolvedTrue(String userId);

    long countByUserId(String userId);
}