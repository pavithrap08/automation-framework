package com.regression.framework.automation_framework.service;

import com.regression.framework.automation_framework.domain.ExecutionStatus;
import com.regression.framework.automation_framework.domain.TestExecutionEntity;
import com.regression.framework.automation_framework.dto.AnalyticsDto;
import com.regression.framework.automation_framework.repository.TestExecutionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnalyticsService {

    private final TestExecutionRepository repository;

    public AnalyticsService(TestExecutionRepository repository) {
        this.repository = repository;
    }

    public AnalyticsDto getOverallAnalytics() {
        List<TestExecutionEntity> list = repository.findAll();
        return buildAnalytics(list);
    }

    public AnalyticsDto getSuiteAnalytics(Long suiteId) {
        List<TestExecutionEntity> list = repository.findBySuiteId(suiteId);
        return buildAnalytics(list);
    }

    private AnalyticsDto buildAnalytics(List<TestExecutionEntity> list) {
        long total = list.size();
        long passed = list.stream()
                .filter(e -> e.getStatus() == ExecutionStatus.PASSED)
                .count();
        long failed = list.stream()
                .filter(e -> e.getStatus() == ExecutionStatus.FAILED)
                .count();

        return new AnalyticsDto(total, passed, failed);
    }
}
