package com.paymentsystem.models;

import com.paymentsystem.utils.UserIdGenerator;
import java.time.LocalDateTime;

public class AuditLog {
    private final String id;
    private final String action;
    private final String performedBy;
    private final LocalDateTime timestamp;
    private final String details;

    public AuditLog(String action, String performedBy, String details) {
        this.id = UserIdGenerator.generateId();
        this.action = action;
        this.performedBy = performedBy;
        this.details = details;
        this.timestamp = LocalDateTime.now();
    }


    public String getId() { return id; }
    public String getAction() { return action; }
    public String getPerformedBy() { return performedBy; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public String getDetails() { return details; }

    @Override
    public String toString() {
        return String.format("[%s] %s by %s - %s",
                timestamp, action, performedBy, details);
    }
}

