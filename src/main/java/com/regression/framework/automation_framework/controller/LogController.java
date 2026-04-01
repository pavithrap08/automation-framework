package com.regression.framework.automation_framework.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.regression.framework.automation_framework.service.LogService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/logs")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @PostMapping("/collect")
    public String collectLog(@RequestParam String message) {
        return logService.collectLog(message);
    }
}
