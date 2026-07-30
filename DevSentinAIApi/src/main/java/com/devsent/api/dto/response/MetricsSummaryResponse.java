package com.devsent.api.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MetricsSummaryResponse {

    private Long totalReviewsProcessed;
    private Double cacheHitRatePercentage;
    private Long averageLatencyMs;
    private Long totalSecurityAlertsFound;
}
