package com.regression.framework.automation_framework.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.regression.framework.automation_framework.dto.TestCreateRequest;
import com.regression.framework.automation_framework.dto.TestResponse;
import com.regression.framework.automation_framework.service.ExecutionService;
import com.regression.framework.automation_framework.service.TestCaseService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/tests")
public class TestCaseController {

    private final TestCaseService service;
    private final ExecutionService executionService;

    public TestCaseController(TestCaseService service, ExecutionService executionService) {
        this.service = service;
        this.executionService = executionService;
    }

    @PostMapping("/integrate")
    @ResponseStatus(HttpStatus.CREATED)
    public TestResponse integrate(@Valid @RequestBody TestCreateRequest req) {
        return service.integrate(req);
    }

    @GetMapping("/{id}")
    public TestResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<TestResponse> listAll() {
        return service.listAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    @PostMapping("/run/{id}")
    public String runTest(@PathVariable Long id) {
        TestResponse test = service.getById(id);
        return executionService.runTest(id, test.getClassName(), test.getMethodName());
    }
    @PostMapping("/run/parallel")
public String runParallel(@RequestBody List<Long> testIds) {
    return executionService.runTestsInParallel(testIds);
}
}
