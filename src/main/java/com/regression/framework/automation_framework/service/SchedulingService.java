package com.regression.framework.automation_framework.service;

import com.regression.framework.automation_framework.dto.ScheduleStatusDto;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class SchedulingService {

    private final SuiteExecutionService suiteExecutionService;
    private String lastRunMessage = "No scheduled run yet";

    public SchedulingService(SuiteExecutionService suiteExecutionService) {
        this.suiteExecutionService = suiteExecutionService;
    }

    public String triggerSuiteRun(Long suiteId) {
        String result = suiteExecutionService.runSuiteInParallel(suiteId);
        lastRunMessage = "Manual schedule trigger at " + LocalDateTime.now() + " -> " + result;
        return lastRunMessage;
    }

    public ScheduleStatusDto getScheduleStatus() {
        return new ScheduleStatusDto("Scheduler Active", lastRunMessage);
    }

    @Scheduled(cron = "0 0 9 * * ?")
    public void scheduledDailyRun() {
        try {
            String result = suiteExecutionService.runSuiteInParallel(1L);
            lastRunMessage = "Auto scheduled run at " + LocalDateTime.now() + " -> " + result;
        } catch (Exception e) {
            lastRunMessage = "Auto scheduled run failed at " + LocalDateTime.now() + " -> " + e.getMessage();
        }
    }
}
