package com.regression.framework.automation_framework.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.regression.framework.automation_framework.dto.ExecutionSummaryDto;
import com.regression.framework.automation_framework.service.ExecutionService;
@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/analytics")

public class AnalyticsController {

    private final ExecutionService executionService;

    public AnalyticsController(ExecutionService executionService) {
        this.executionService = executionService;
    }

    @GetMapping
    public ExecutionSummaryDto getSummary() {
        return executionService.getExecutionSummary();
    }
}