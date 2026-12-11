package com.teamup.service;

import java.util.UUID;

import com.teamup.model.JoinRequest;
import com.teamup.model.Project;
import com.teamup.model.RequestStatus;
import com.teamup.model.Student;
import com.teamup.notification.NotificationService;
import com.teamup.repository.JoinRequestRepository;

public class RequestService {

    private final JoinRequestRepository requestRepository;
    private final NotificationService notifications;

    public RequestService(JoinRequestRepository requestRepository, NotificationService notifications) {
        this.requestRepository = requestRepository;
        this.notifications = notifications;
    }

    public JoinRequest sendRequest(Student student, Project project) {
        if (project.getMembers().contains(student)) {
            throw new IllegalStateException(student.getName() + " is already a member");
        }
        for (JoinRequest r : requestRepository.findByProjectId(project.getId())) {
            if (r.getStudent().equals(student) && r.getStatus() == RequestStatus.PENDING) {
                throw new IllegalStateException("Duplicate pending request");
            }
        }

        JoinRequest request = new JoinRequest(UUID.randomUUID().toString(), student, project);
        requestRepository.save(request);
        notifications.notifyUser(project.getOwner().getName(),
                student.getName() + " asked to join " + project.getTitle());
        return request;
    }

    public synchronized boolean accept(JoinRequest request) {
        if (request.getStatus() != RequestStatus.PENDING) {
            return false;
        }

        boolean added = request.getProject().addMember(request.getStudent());
        if (added) {
            request.setStatus(RequestStatus.ACCEPTED);
            notifications.notifyUser(request.getStudent().getName(),
                    "You were accepted into " + request.getProject().getTitle());
        } else {
            request.setStatus(RequestStatus.REJECTED);
            notifications.notifyUser(request.getStudent().getName(),
                    request.getProject().getTitle() + " is full");
        }
        return added;
    }

    public void reject(JoinRequest request) {
        if (request.getStatus() != RequestStatus.PENDING) {
            return;
        }
        request.setStatus(RequestStatus.REJECTED);
        notifications.notifyUser(request.getStudent().getName(),
                "Your request to " + request.getProject().getTitle() + " was rejected");
    }
}
