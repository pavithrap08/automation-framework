package com.regression.framework.automation_framework.dto;

public class AnalyticsDto {

    private long total;
    private long passed;
    private long failed;
    private double successRate;

    public AnalyticsDto(long total, long passed, long failed) {
        this.total = total;
        this.passed = passed;
        this.failed = failed;
        this.successRate = total == 0 ? 0 : (passed * 100.0) / total;
    }

    public long getTotal() { return total; }
    public long getPassed() { return passed; }
    public long getFailed() { return failed; }
    public double getSuccessRate() { return successRate; }
}
