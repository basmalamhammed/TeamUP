package com.teamup.notification;

public interface Notifier {
    void send(String recipientName, String message);
}