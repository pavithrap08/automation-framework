package com.regression.framework.automation_framework.dto;

public class ScheduleStatusDto {

    private String status;
    private String lastRunMessage;

    public ScheduleStatusDto(String status, String lastRunMessage) {
        this.status = status;
        this.lastRunMessage = lastRunMessage;
    }

    public String getStatus() {
        return status;
    }

    public String getLastRunMessage() {
        return lastRunMessage;
    }
}
