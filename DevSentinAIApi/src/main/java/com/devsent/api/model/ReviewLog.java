package com.devsent.api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import com.devsent.api.model.Enums.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "review_logs", indexes = {
        @Index(name = "idx_repo_pr", columnList = "repositoryName, pullNumber"),
        @Index(name = "idx_commit_sha", columnList = "commitSha")
})
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReviewLog {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String repositoryName;

    @Column(nullable = false)
    private Integer pullNumber;

    @Column(nullable = false, length = 40)
    private String commitSha;

    @Column(nullable = false)
    private String prAuthor;

    @Column(length = 500)
    private String prTitle;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReviewStatus reviewStatus;

    private Integer qualityScore;

    @Column(columnDefinition = "TEXT")
    private String summary;

    @Builder.Default
    @Column(nullable = false)
    private Boolean isCacheHit = false;

    private Long executionTimeMs;

    private Integer tokensUsed;

    @OneToMany(mappedBy = "reviewLog", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @Builder.Default
    private List<SecurityAlert> securityAlerts = new ArrayList<>();

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;
}