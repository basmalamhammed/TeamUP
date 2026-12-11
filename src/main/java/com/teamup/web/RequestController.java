package com.teamup.web;

import com.teamup.model.JoinRequest;
import com.teamup.model.Project;
import com.teamup.model.Student;
import com.teamup.repository.JoinRequestRepository;
import com.teamup.repository.ProjectRepository;
import com.teamup.repository.StudentRepository;
import com.teamup.service.RequestService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api")
public class RequestController {
    private final RequestService requestService;
    private final JoinRequestRepository requests;
    private final ProjectRepository projects;
    private final StudentRepository students;

    public RequestController(RequestService requestService, JoinRequestRepository requests,
                             ProjectRepository projects, StudentRepository students) {
        this.requestService = requestService;
        this.requests = requests;
        this.projects = projects;
        this.students = students;
    }

    public record JoinBody(String studentId) {}
    public record RequestDto(String id, String studentId, String studentName, String status) {
        static RequestDto of(JoinRequest r) {
            return new RequestDto(r.getId(), r.getStudent().getId(),
                    r.getStudent().getName(), r.getStatus().name());
        }
    }

    @PostMapping("/projects/{projectId}/requests")
    public RequestDto send(@PathVariable String projectId, @RequestBody JoinBody body) {
        Project p = projects.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
        Student s = students.findById(body.studentId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found"));
        try {
            return RequestDto.of(requestService.sendRequest(s, p));
        } catch (IllegalStateException e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, e.getMessage());
        }
    }

    @GetMapping("/projects/{projectId}/requests")
    public List<RequestDto> list(@PathVariable String projectId) {
        return requests.findByProjectId(projectId).stream().map(RequestDto::of).toList();
    }

    @PostMapping("/requests/{id}/accept")
    public RequestDto accept(@PathVariable String id) {
        JoinRequest r = find(id);
        requestService.accept(r);
        return RequestDto.of(r);
    }

    @PostMapping("/requests/{id}/reject")
    public RequestDto reject(@PathVariable String id) {
        JoinRequest r = find(id);
        requestService.reject(r);
        return RequestDto.of(r);
    }

    private JoinRequest find(String id) {
        return requests.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Request not found"));
    }
}