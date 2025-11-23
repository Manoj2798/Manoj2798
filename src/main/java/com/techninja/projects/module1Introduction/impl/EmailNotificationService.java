package com.techninja.projects.module1Introduction.impl;

import com.techninja.projects.module1Introduction.NotificationService;

public class EmailNotificationService implements NotificationService {

    @Override
    public void sendMessage(String message) {
        System.out.println("Notification Service: Email " +message);
    }
}
