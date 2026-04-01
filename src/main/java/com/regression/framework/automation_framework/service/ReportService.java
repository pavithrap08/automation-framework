package com.regression.framework.automation_framework.service;

import com.regression.framework.automation_framework.domain.TestExecutionEntity;
import com.regression.framework.automation_framework.repository.TestExecutionRepository;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

@Service
public class ReportService {

    private final TestExecutionRepository executionRepository;

    public ReportService(TestExecutionRepository executionRepository) {
        this.executionRepository = executionRepository;
    }

    public String generateCsvReport() {
        List<TestExecutionEntity> executions = executionRepository.findAll();

        File reportsDir = new File("reports");
        if (!reportsDir.exists()) {
            reportsDir.mkdirs();
        }

        File reportFile = new File(reportsDir, "execution-report.csv");

        try (FileWriter writer = new FileWriter(reportFile)) {
            writer.append("ExecutionId,SuiteId,Status,StartTime,EndTime\n");

            for (TestExecutionEntity execution : executions) {
                writer.append(String.valueOf(execution.getId())).append(",");
                writer.append(String.valueOf(execution.getSuiteId())).append(",");
                writer.append(String.valueOf(execution.getStatus())).append(",");
                writer.append(String.valueOf(execution.getStartTime())).append(",");
                writer.append(String.valueOf(execution.getEndTime())).append("\n");
            }

            return "CSV report generated successfully at: " + reportFile.getAbsolutePath();
        } catch (IOException e) {
            throw new RuntimeException("Failed to generate CSV report: " + e.getMessage());
        }
    }
}
