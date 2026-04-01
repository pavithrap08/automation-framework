package com.regression.framework.automation_framework.service;

import java.io.File;
import java.io.FileWriter;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.springframework.stereotype.Service;

import com.regression.framework.automation_framework.domain.ExecutionStatus;
import com.regression.framework.automation_framework.domain.TestExecutionEntity;
import com.regression.framework.automation_framework.dto.ExecutionSummaryDto;
import com.regression.framework.automation_framework.repository.TestExecutionRepository;

import io.github.bonigarcia.wdm.WebDriverManager;

@Service
public class ExecutionService {

    private final TestExecutionRepository executionRepository;
    private String lastScreenshotPath = "No Screenshot";

    public ExecutionService(TestExecutionRepository executionRepository) {
        this.executionRepository = executionRepository;
    }

    public String getLastScreenshotPath() {
        return lastScreenshotPath;
    }

    // ================= SCREENSHOT =================
    private String takeScreenshot(WebDriver driver, Long testId) {
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            String fileName = "test_" + testId + "_" + System.currentTimeMillis() + ".png";
            Path path = Paths.get("reports", "screenshots", fileName);
            Files.createDirectories(path.getParent());
            Files.copy(src.toPath(), path);
            return path.toString();
        } catch (Exception e) {
            return "Screenshot Failed: " + e.getMessage();
        }
    }

    // ================= SINGLE TEST EXECUTION =================
    public String runTest(Long testCaseId, String className, String methodName) {

        WebDriver driver = null;
        lastScreenshotPath = "No Screenshot";

        // Ensure reports folder exists
        new File("reports").mkdirs();

        try {
            // UI test → open browser
            if (className.toLowerCase().contains(".ui.")) {
                WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
            }

            // Reflection execution
            Class<?> clazz = Class.forName(className);
            Object instance = clazz.getDeclaredConstructor().newInstance();
            Method method = clazz.getMethod(methodName);
            method.invoke(instance);

            // Close browser
            if (driver != null) {
                driver.quit();
            }

            // HTML Report
            generateHtmlReport(testCaseId, className, methodName, "PASS", null);

            // Text report
            try (FileWriter writer = new FileWriter("reports/results.txt", true)) {
                writer.write("Test ID: " + testCaseId +
                        " | Class: " + className +
                        " | Method: " + methodName +
                        " | Status: PASS\n");
            }

            return "Test executed successfully";

        } catch (Exception e) {

            if (driver != null) {
                lastScreenshotPath = takeScreenshot(driver, testCaseId);
                driver.quit();
            }

            System.out.println("Test failed. Screenshot path: " + lastScreenshotPath);

            // HTML Report
            generateHtmlReport(testCaseId, className, methodName, "FAIL", lastScreenshotPath);

            // Text report
            try (FileWriter writer = new FileWriter("reports/results.txt", true)) {
                writer.write("Test ID: " + testCaseId +
                        " | Class: " + className +
                        " | Method: " + methodName +
                        " | Status: FAIL" +
                        " | Screenshot: " + lastScreenshotPath + "\n");
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            return "Test execution failed: " + e.getMessage();
        }
    }

    // ================= HTML REPORT =================
    private void generateHtmlReport(Long testCaseId, String className, String methodName, String status, String screenshotPath) {

        try {
            File file = new File("reports/report.html");
            boolean fileExists = file.exists();

            FileWriter writer = new FileWriter(file, true);

            if (!fileExists) {
                writer.write("<html><head><title>Test Report</title></head><body>");
                writer.write("<h2>Automation Test Report</h2>");
                writer.write("<table border='1' style='border-collapse: collapse;'>");
                writer.write("<tr><th>Test ID</th><th>Class</th><th>Method</th><th>Status</th><th>Screenshot</th></tr>");
            }

            String color = status.equals("PASS") ? "green" : "red";

            writer.write("<tr>");
            writer.write("<td>" + testCaseId + "</td>");
            writer.write("<td>" + className + "</td>");
            writer.write("<td>" + methodName + "</td>");
            writer.write("<td style='color:" + color + "'>" + status + "</td>");

            if (screenshotPath != null && !screenshotPath.equals("No Screenshot")) {
                writer.write("<td><a href='" + screenshotPath + "'>View</a></td>");
            } else {
                writer.write("<td>-</td>");
            }

            writer.write("</tr>");
            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= PARALLEL EXECUTION =================
    public String runTestsInParallel(List<Long> testIds) {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        for (Long id : testIds) {
            executor.submit(() -> {
                try {
                    System.out.println("Running test ID: " + id);

                    // TEMP safe version
                    runTest(id, "com.tests.api.AuthTests", "validLogin");

                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
        }

        executor.shutdown();

        return "Parallel execution started";
    }

    // ================= ANALYTICS =================
    public ExecutionSummaryDto getExecutionSummary() {

        List<TestExecutionEntity> executions = executionRepository.findAll();

        long total = executions.size();

        long passed = executions.stream()
                .filter(e -> e.getStatus() == ExecutionStatus.PASSED)
                .count();

        long failed = executions.stream()
                .filter(e -> e.getStatus() == ExecutionStatus.FAILED)
                .count();

        return new ExecutionSummaryDto(total, passed, failed);
    }
}
