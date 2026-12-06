package com.sachin.issueflow.issue;

import java.time.Instant;

public record IssueResponse(
    Long id, String title, String description, IssuePriority priority,
    IssueStatus status, Instant createdAt, Instant updatedAt
) {
    public static IssueResponse from(Issue issue) {
        return new IssueResponse(issue.getId(), issue.getTitle(), issue.getDescription(),
            issue.getPriority(), issue.getStatus(), issue.getCreatedAt(), issue.getUpdatedAt());
    }
}
