package com.finpulse.service;

import com.finpulse.entity.Notification;

import java.util.List;

public interface NotificationService {
    void createNotification(Long userId, String message, String type);
    List<Notification> getUserNotifications(Long userId);
    List<Notification> getUnreadNotifications(Long userId);
    long getUnreadCount(Long userId);
    void markAsRead(Long notificationId);
    void markAllAsRead(Long userId);
}