package com.sachin.issueflow.issue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class IssueServiceTest {
    @Mock IssueRepository repository;
    @InjectMocks IssueService service;

    @Test
    void filtersIssuesByStatusAndPriority() {
        Issue issue = new Issue();
        issue.setTitle("Payment callback");
        issue.setDescription("Investigate callback failures");
        issue.setPriority(IssuePriority.HIGH);
        issue.setStatus(IssueStatus.OPEN);

        when(repository.findByStatusAndPriority(
            eq(IssueStatus.OPEN), eq(IssuePriority.HIGH), any(PageRequest.class)
        )).thenReturn(new PageImpl<>(List.of(issue)));

        var result = service.findAll(IssueStatus.OPEN, IssuePriority.HIGH, PageRequest.of(0, 10));

        assertEquals(1, result.getTotalElements());
        verify(repository).findByStatusAndPriority(
            eq(IssueStatus.OPEN), eq(IssuePriority.HIGH), any(PageRequest.class)
        );
    }
}
