package com.teamup.notification;

public class ConsoleNotifier implements Notifier {
    @Override
    public void send(String recipientName, String message) {
        System.out.println("[Notification -> " + recipientName + "] " + message);
    }
}