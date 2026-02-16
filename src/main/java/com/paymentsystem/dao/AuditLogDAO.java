package com.paymentsystem.dao;

import com.paymentsystem.models.AuditLog;
import java.util.List;

public interface AuditLogDAO {
    void save(AuditLog log);
    List<AuditLog> findAll();
    List<AuditLog> findByUser(String username);
}
