package com.devsent.api.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
public class GitHubWebhookPayload {

    @NotBlank(message = "Action is required")
    private String action;

    @NotNull(message = "Pull Request details are required")
    @JsonProperty("pull_request")
    private PullRequestDetails pullRequest;

    @NotNull(message = "Repository details are required")
    private RepositoryDetails repository;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class PullRequestDetails {

        @NotNull(message = "PR Number is required")
        private Integer number;

        private String title;

        private UserDetails user;

        private HeadDetails head;


        @JsonProperty("diff_url")
        private String diffUrl;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class UserDetails {
        @NotBlank(message = "GitHub username is required")
        private String login;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HeadDetails {
        @NotBlank(message = "Commit SHA is required")
        private String sha;
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class RepositoryDetails {
        @NotBlank(message = "Full repository name is required")
        @JsonProperty("full_name")
        private String fullName;
    }
}