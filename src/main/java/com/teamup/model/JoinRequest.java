package com.teamup.model;

public class JoinRequest {
    private final String id;
    private final Student student;
    private final Project project;
    private RequestStatus status = RequestStatus.PENDING;

    public JoinRequest(String id, Student student, Project project) {
        this.id = id;
        this.student = student;
        this.project = project;
    }

    public String getId() { return id; }
    public Student getStudent() { return student; }
    public Project getProject() { return project; }
    public RequestStatus getStatus() { return status; }
    public void setStatus(RequestStatus status) { this.status = status; }
}