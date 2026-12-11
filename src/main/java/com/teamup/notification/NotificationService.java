package com.teamup.notification;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class NotificationService {
    private record Notification(String recipient, String message) {}

    private final BlockingQueue<Notification> queue = new LinkedBlockingQueue<>();
    private final Notifier notifier;
    private final Thread worker;
    private volatile boolean running = true;

    public NotificationService(Notifier notifier) {
        this.notifier = notifier;
        this.worker = new Thread(this::processQueue, "notification-worker");
        this.worker.start();
    }

   
    public void notifyUser(String recipient, String message) {
        queue.offer(new Notification(recipient, message));
    }

    private void processQueue() {
        while (running || !queue.isEmpty()) {
            try {
                Notification n = queue.take();
                if (n.recipient() == null) break; 
                notifier.send(n.recipient(), n.message());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }


    public void shutdown() throws InterruptedException {
        running = false;
        queue.offer(new Notification(null, null));
        worker.join();
    }
}