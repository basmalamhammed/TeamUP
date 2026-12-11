package com.teamup;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

import com.teamup.model.JoinRequest;
import com.teamup.model.Project;
import com.teamup.model.Student;
import com.teamup.notification.ConsoleNotifier;
import com.teamup.notification.NotificationService;
import com.teamup.repository.InMemoryJoinRequestRepository;
import com.teamup.service.RequestService;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        NotificationService notifications = new NotificationService(new ConsoleNotifier());
        RequestService requests = new RequestService(new InMemoryJoinRequestRepository(), notifications);

        Student owner = new Student("0", "Sara", "sara@mail.com");

        Project project = new Project("p1", "TeamUp", "Student platform", owner, 3);

        List<JoinRequest> all = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            Student s = new Student(String.valueOf(i), "Student" + i, "s" + i + "@mail.com");
            all.add(requests.sendRequest(s, project));
        }

        AtomicInteger accepted = new AtomicInteger();
        List<Thread> threads = new ArrayList<>();
        for (JoinRequest r : all) {
            Thread t = new Thread(() -> {
                if (requests.accept(r)) {
                    accepted.incrementAndGet();
                }
            });
            threads.add(t);
        }
        threads.forEach(Thread::start);
        for (Thread t : threads) {
            t.join();
        }

        notifications.shutdown();

        System.out.println("----");
        System.out.println("Accepted: " + accepted.get() + " (expected 2)");
        System.out.println("Members: " + project.getMembers().size() + "/" + project.getMaxMembers());
    }
}
