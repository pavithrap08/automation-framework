package com.regression.framework.automation_framework.service;

import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

@Service
public class LogService {

    public String collectLog(String message) {
        File logsDir = new File("logs");
        if (!logsDir.exists()) {
            logsDir.mkdirs();
        }

        File logFile = new File(logsDir, "framework.log");

        try (FileWriter writer = new FileWriter(logFile, true)) {
            writer.append(LocalDateTime.now().toString())
                    .append(" - ")
                    .append(message)
                    .append("\n");

            return "Log collected successfully at: " + logFile.getAbsolutePath();
        } catch (IOException e) {
            throw new RuntimeException("Failed to collect log: " + e.getMessage());
        }
    }
}
