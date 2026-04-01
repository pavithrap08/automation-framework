package com.regression.framework.automation_framework.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.regression.framework.automation_framework.dto.ScheduleStatusDto;
import com.regression.framework.automation_framework.service.SchedulingService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    private final SchedulingService schedulingService;

    public ScheduleController(SchedulingService schedulingService) {
        this.schedulingService = schedulingService;
    }

    @PostMapping("/run/{suiteId}")
    public String runScheduledSuite(@PathVariable Long suiteId) {
        return schedulingService.triggerSuiteRun(suiteId);
    }

    @GetMapping("/status")
    public ScheduleStatusDto getScheduleStatus() {
        return schedulingService.getScheduleStatus();
    }
}
