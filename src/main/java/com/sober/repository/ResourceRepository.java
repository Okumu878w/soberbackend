package com.sober.repository;

import com.sober.model.Resource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceRepository extends JpaRepository<Resource, String> {
    Page<Resource> findByIsActiveTrueOrderByCreatedAtDesc(Pageable pageable);
    Page<Resource> findByResourceTypeAndIsActiveTrueOrderByCreatedAtDesc(
            Resource.ResourceType resourceType, Pageable pageable);
}