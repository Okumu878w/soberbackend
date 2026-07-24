package com.sober.repository;

import com.sober.model.TrackingLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface TrackingLogRepository extends JpaRepository<TrackingLog, String> {

    List<TrackingLog> findByUserIdOrderByLogDateDesc(String userId);

    Optional<TrackingLog> findByUserIdAndLogDate(String userId, LocalDate date);

    @Query("SELECT t FROM TrackingLog t WHERE t.user.id = :userId AND t.logDate BETWEEN :start AND :end ORDER BY t.logDate ASC")
    List<TrackingLog> findByUserIdAndDateRange(String userId, LocalDate start, LocalDate end);

    @Query("SELECT COUNT(t) FROM TrackingLog t WHERE t.user.id = :userId AND t.alcoholFreeDay = true")
    long countAlcoholFreeDays(String userId);
}