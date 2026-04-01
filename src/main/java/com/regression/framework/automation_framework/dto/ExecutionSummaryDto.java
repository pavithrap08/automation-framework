package com.regression.framework.automation_framework.dto;

public class ExecutionSummaryDto {

    private long totalExecutions;
    private long passed;
    private long failed;

    public ExecutionSummaryDto(long totalExecutions, long passed, long failed) {
        this.totalExecutions = totalExecutions;
        this.passed = passed;
        this.failed = failed;
    }

    public long getTotalExecutions() {
        return totalExecutions;
    }

    public void setTotalExecutions(long totalExecutions) {
        this.totalExecutions = totalExecutions;
    }

    public long getPassed() {
        return passed;
    }

    public void setPassed(long passed) {
        this.passed = passed;
    }

    public long getFailed() {
        return failed;
    }

    public void setFailed(long failed) {
        this.failed = failed;
    }
}
