package com.finpulse.service.impl;

import com.finpulse.entity.AuditLog;
import com.finpulse.repository.AuditLogRepository;
import com.finpulse.service.AuditLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditLogServiceImpl implements AuditLogService {

    @Autowired
    private AuditLogRepository auditLogRepository;

    @Override
    public void log(String action, String entityType, Long entityId, String performedBy, String details, String ipAddress) {
        AuditLog auditLog = AuditLog.builder()
                .action(action)
                .entityType(entityType)
                .entityId(entityId)
                .performedBy(performedBy)
                .details(details)
                .ipAddress(ipAddress)
                .build();

        auditLogRepository.save(auditLog);
    }

    @Override
    public List<AuditLog> getAllLogs() {
        return auditLogRepository.findAllByOrderByCreatedAtDesc();
    }

    @Override
    public List<AuditLog> getUserLogs(String username) {
        return auditLogRepository.findByPerformedByOrderByCreatedAtDesc(username);
    }
}