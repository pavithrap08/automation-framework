package com.regression.framework.automation_framework.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.regression.framework.automation_framework.domain.TestResultEntity;
import com.regression.framework.automation_framework.repository.TestResultRepository;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/results")
public class TestResultController {

    private final TestResultRepository testResultRepository;

    public TestResultController(TestResultRepository testResultRepository) {
        this.testResultRepository = testResultRepository;
    }

    @GetMapping
    public List<TestResultEntity> getAllResults() {
        return testResultRepository.findAll();
    }

    @GetMapping("/test/{testCaseId}")
    public List<TestResultEntity> getResultsByTestCase(@PathVariable Long testCaseId) {
        return testResultRepository.findByTestCaseId(testCaseId);
    }
}
