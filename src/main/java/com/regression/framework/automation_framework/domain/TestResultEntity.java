package com.regression.framework.automation_framework.domain;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "test_result")
public class TestResultEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "test_case_id", nullable = false)
    private Long testCaseId;

    @Column(nullable = false, length = 20)
    private String status;

    @Column(length = 500)
    private String message;

    @Column(name = "executed_at", nullable = false)
    private Instant executedAt = Instant.now();

    public Long getId() { return id; }

    public Long getTestCaseId() { return testCaseId; }
    public void setTestCaseId(Long testCaseId) { this.testCaseId = testCaseId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public Instant getExecutedAt() { return executedAt; }
    public void setExecutedAt(Instant executedAt) { this.executedAt = executedAt; }
}
