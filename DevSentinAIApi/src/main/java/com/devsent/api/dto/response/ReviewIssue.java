package com.devsent.api.dto.response;

import com.devsent.api.model.Enums.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewIssue {

    private String filePath;
    private Integer lineNumber;
    private Severity severity;
    private Category category;
    private String title;
    private String description;
    private String suggestedFix;
}