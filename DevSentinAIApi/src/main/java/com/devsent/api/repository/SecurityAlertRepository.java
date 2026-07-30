package com.devsent.api.repository;

import com.devsent.api.model.Enums.*;
import com.devsent.api.model.SecurityAlert;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface SecurityAlertRepository extends JpaRepository<SecurityAlert, UUID>{

 // 1. Find all security alerts for a specific review log ID
    List<SecurityAlert> findByReviewLogId(UUID reviewLogId);

    // 2. Find critical alerts across repositories
    List<SecurityAlert> findBySeverity(Severity severity);

    // 3. Count total security alerts found by category (e.g. SECURITY vs PERFORMANCE)
    long countByCategory(Category category);

    // 4. Count total critical security alerts found across all PRs
    @Query("SELECT COUNT(s) FROM SecurityAlert s WHERE s.severity = 'CRITICAL'")
    Long countCriticalAlerts();
}
