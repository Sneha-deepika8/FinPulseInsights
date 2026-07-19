package com.finpulse.service;

import com.finpulse.entity.AuditLog;

import java.util.List;

public interface AuditLogService {
    void log(String action, String entityType, Long entityId, String performedBy, String details, String ipAddress);
    List<AuditLog> getAllLogs();
    List<AuditLog> getUserLogs(String username);
}