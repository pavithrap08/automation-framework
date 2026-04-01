package com.regression.framework.automation_framework.controller;
import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.regression.framework.automation_framework.domain.TestSuiteEntity;
import com.regression.framework.automation_framework.dto.SuiteCreateRequest;
import com.regression.framework.automation_framework.service.SuiteExecutionService;
import com.regression.framework.automation_framework.service.SuiteService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/suites")
public class SuiteController {

    private final SuiteService suiteService;
    private final SuiteExecutionService suiteExecutionService;

    public SuiteController(SuiteService suiteService,
                           SuiteExecutionService suiteExecutionService) {
        this.suiteService = suiteService;
        this.suiteExecutionService = suiteExecutionService;
    }

    @PostMapping
    public TestSuiteEntity createSuite(@RequestBody SuiteCreateRequest req) {
        return suiteService.createSuite(req);
    }

    @GetMapping
    public List<TestSuiteEntity> getAllSuites() {
        return suiteService.listSuites();
    }

    @GetMapping("/{id}")
    public TestSuiteEntity getSuiteById(@PathVariable Long id) {
        return suiteService.getSuite(id);
    }

    @PostMapping("/{suiteId}/tests/{testId}")
    public TestSuiteEntity addTestToSuite(@PathVariable Long suiteId, @PathVariable Long testId) {
        return suiteService.addTestToSuite(suiteId, testId);
    }

    @PostMapping("/run/{id}")
    public String runSuite(@PathVariable Long id) {
        return suiteExecutionService.runSuiteInParallel(id);
    }
}
