package com.regression.framework.automation_framework.service;

import com.regression.framework.automation_framework.domain.TestCaseEntity;
import com.regression.framework.automation_framework.domain.TestSuiteEntity;
import com.regression.framework.automation_framework.repository.TestSuiteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.*;

@Service
public class SuiteExecutionService {

    private final TestSuiteRepository testSuiteRepository;
    private final ExecutionService executionService;

    public SuiteExecutionService(TestSuiteRepository testSuiteRepository,
                                 ExecutionService executionService) {
        this.testSuiteRepository = testSuiteRepository;
        this.executionService = executionService;
    }

    @Transactional(readOnly = true)
    public String runSuiteInParallel(Long suiteId) {
        TestSuiteEntity suite = testSuiteRepository.findById(suiteId)
                .orElseThrow(() -> new RuntimeException("Suite not found with id: " + suiteId));

        Set<TestCaseEntity> testCases = suite.getTestCases();

        if (testCases == null || testCases.isEmpty()) {
            return "No test cases found in suite";
        }

        int poolSize = Math.min(testCases.size(), 5);
        ExecutorService executorService = Executors.newFixedThreadPool(poolSize);

        List<Future<String>> futures = new ArrayList<>();

        for (TestCaseEntity testCase : testCases) {
            Future<String> future = executorService.submit(() ->
                    executionService.runTest(
                            testCase.getId(),
                            testCase.getClassName(),
                            testCase.getMethodName()
                    )
            );
            futures.add(future);
        }

        int passedCount = 0;
        int failedCount = 0;

        for (Future<String> future : futures) {
            try {
                String result = future.get();
                if (result != null && result.toLowerCase().contains("successfully")) {
                    passedCount++;
                } else {
                    failedCount++;
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                failedCount++;
            } catch (ExecutionException e) {
                failedCount++;
            }
        }

        executorService.shutdown();

        return "Suite executed in parallel. Passed: " + passedCount + ", Failed: " + failedCount;
    }
}
