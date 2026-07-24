package com.sober.repository;

import com.sober.model.VirtualSupportGroup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface VirtualSupportGroupRepository extends JpaRepository<VirtualSupportGroup, String> {

    List<VirtualSupportGroup> findByIsActiveTrueAndScheduledTimeAfterOrderByScheduledTimeAsc(
            LocalDateTime now);

    @Query("SELECT g FROM VirtualSupportGroup g JOIN g.members m WHERE m.id = :userId AND g.isActive = true ORDER BY g.scheduledTime ASC")
    List<VirtualSupportGroup> findGroupsByMember(String userId);

    List<VirtualSupportGroup> findByHostIdAndIsActiveTrueOrderByScheduledTimeDesc(String hostId);
}