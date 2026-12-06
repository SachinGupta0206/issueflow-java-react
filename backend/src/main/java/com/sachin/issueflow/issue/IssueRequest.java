package com.sachin.issueflow.issue;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record IssueRequest(
    @NotBlank @Size(max = 120) String title,
    @NotBlank @Size(max = 2000) String description,
    @NotNull IssuePriority priority,
    @NotNull IssueStatus status
) {}
