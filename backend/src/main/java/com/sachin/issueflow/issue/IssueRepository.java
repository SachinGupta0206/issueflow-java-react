package com.sachin.issueflow.issue;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IssueRepository extends JpaRepository<Issue, Long> {
    Page<Issue> findByStatus(IssueStatus status, Pageable pageable);
    Page<Issue> findByPriority(IssuePriority priority, Pageable pageable);
    Page<Issue> findByStatusAndPriority(IssueStatus status, IssuePriority priority, Pageable pageable);
}
