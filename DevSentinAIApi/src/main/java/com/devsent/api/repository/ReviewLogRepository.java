package com.devsent.api.repository;

import com.devsent.api.model.Enums;
import com.devsent.api.model.ReviewLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ReviewLogRepository extends JpaRepository<ReviewLog, UUID> {

    // Find a specific review log by repo and PR number
    List<ReviewLog> findByRepositoryNameAndPullNumber(String repositoryName, Integer pullNumber);

    // Find by commit SHA (used to check if a commit was already reviewed)
    Optional<ReviewLog> findByCommitSha(String commitSha);

    // Find logs by status with pagination
    Page<ReviewLog> findByReviewStatus(Enums.ReviewStatus reviewStatus, Pageable pageable);

    // Custom JPQL Query: Calculate average latency in milliseconds
    @Query("select AVG (r.executionTimeMs) from ReviewLog  r WHERE r.reviewStatus='COMPLETED'")
    Double findAverageExecutionTimeMs();

    // Custom JPQL Query: Calculate total vector cache hits
    @Query("SELECT count(r) FROM ReviewLog r where r.isCacheHit=true ")
    Long countTotalCacheHits();
}