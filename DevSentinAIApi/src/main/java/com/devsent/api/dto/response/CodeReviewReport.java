package com.devsent.api.dto.response;

import java.util.List;

public class CodeReviewReport {
    private String summary;
    private Integer qualityScore; // 1 to 100
    private List<ReviewIssue> issues;
}
