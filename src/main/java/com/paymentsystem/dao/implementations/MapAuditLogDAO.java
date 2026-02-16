package com.paymentsystem.dao.implementations;

import com.paymentsystem.dao.AuditLogDAO;
import com.paymentsystem.models.AuditLog;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class MapAuditLogDAO implements AuditLogDAO {

    private final List<AuditLog> logs = new CopyOnWriteArrayList<>();

    @Override
    public void save(AuditLog log) {
        logs.add(log);
    }

    @Override
    public List<AuditLog> findAll() {
        return List.copyOf(logs);
    }

    @Override
    public List<AuditLog> findByUser(String username) {
        return logs.stream()
                .filter(log -> log.getPerformedBy().equalsIgnoreCase(username))
                .collect(Collectors.toList());
    }
}
