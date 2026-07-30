package com.devsent.api.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PullRequestEvent {

    @NotBlank(message = "Repository name cannot be blank")
    private String repoFullName;

    @NotNull(message = "PR number is required")
    @Min(value = 1, message = "PR number must be positive")
    private Integer prNumber;

    @NotBlank(message = "Commit SHA is required")
    @Size(min = 7, max = 40, message = "Commit SHA must be valid")
    private String commitSha;

    @NotBlank(message = "PR Author is required")
    private String prAuthor;

    private String prTitle;
}