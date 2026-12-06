package com.sachin.issueflow.issue;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class IssueService {
    private final IssueRepository repository;

    public IssueService(IssueRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public Page<IssueResponse> findAll(IssueStatus status, IssuePriority priority, Pageable pageable) {
        Page<Issue> page;
        if (status != null && priority != null) page = repository.findByStatusAndPriority(status, priority, pageable);
        else if (status != null) page = repository.findByStatus(status, pageable);
        else if (priority != null) page = repository.findByPriority(priority, pageable);
        else page = repository.findAll(pageable);
        return page.map(IssueResponse::from);
    }

    @Transactional(readOnly = true)
    public IssueResponse findById(Long id) { return IssueResponse.from(getIssue(id)); }

    public IssueResponse create(IssueRequest request) {
        Issue issue = new Issue();
        apply(issue, request);
        return IssueResponse.from(repository.save(issue));
    }

    public IssueResponse update(Long id, IssueRequest request) {
        Issue issue = getIssue(id);
        apply(issue, request);
        return IssueResponse.from(repository.save(issue));
    }

    public void delete(Long id) { repository.delete(getIssue(id)); }

    private Issue getIssue(Long id) {
        return repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Issue not found: " + id));
    }

    private void apply(Issue issue, IssueRequest request) {
        issue.setTitle(request.title().trim());
        issue.setDescription(request.description().trim());
        issue.setPriority(request.priority());
        issue.setStatus(request.status());
    }
}
