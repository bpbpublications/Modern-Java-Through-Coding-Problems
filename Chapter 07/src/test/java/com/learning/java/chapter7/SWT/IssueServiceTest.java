package com.learning.java.chapter7.SWT;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.Arrays;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class IssueServiceTest {
    @Mock
    IssueRepository mockIssueRepository;
    @InjectMocks
    IssueService issueService; // Assumed thin service between UI and repo
    @BeforeEach
    void initMocks() {
        MockitoAnnotations.openMocks(this);
    }
    @Test
    void testAddIssue() throws SQLException {
        Issue issue = new Issue("My Bug", "Desc", "High");
        issueService.add(issue);
        verify(mockIssueRepository, times(1)).addIssue(issue);
    }
    @Test
    void testUpdateIssue() throws SQLException {
        Issue issue = new Issue(1, "Upd", "Desc", "Medium", null);
        issueService.update(issue);
        verify(mockIssueRepository, times(1)).updateIssue(issue);
    }
    @Test
    void testDeleteIssue() throws SQLException {
        issueService.delete(42);
        verify(mockIssueRepository).deleteIssue(42);
    }
    @Test
    void testListIssues() throws SQLException {
        when(mockIssueRepository.listIssues("High")).thenReturn(Arrays.asList(
            new Issue(1, "Issue 1", "desc1", "High", null)
        ));
        var result = issueService.search("High");
        Assertions.assertFalse(result.isEmpty());
        verify(mockIssueRepository).listIssues("High");
    }
}

class IssueService 
{
    private final IssueRepository issueRepository;
    IssueService(IssueRepository repo) { this.issueRepository = repo; }
    void add(Issue issue) throws SQLException { issueRepository.addIssue(issue); }
    void update(Issue issue) throws SQLException { issueRepository.updateIssue(issue); }
    void delete(int id) throws SQLException { issueRepository.deleteIssue(id); }
    java.util.List<Issue> search(String q) throws SQLException { return issueRepository.listIssues(q); }
}
