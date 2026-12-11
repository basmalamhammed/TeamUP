package com.teamup.web;

import com.teamup.matching.MatchResult;
import com.teamup.model.Project;
import com.teamup.model.Student;
import com.teamup.repository.ProjectRepository;
import com.teamup.repository.StudentRepository;
import com.teamup.service.MatchingService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Set;
import java.util.UUID;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectRepository projects;
    private final StudentRepository students;
    private final MatchingService matching;

    public ProjectController(ProjectRepository projects, StudentRepository students, MatchingService matching) {
        this.projects = projects;
        this.students = students;
        this.matching = matching;
    }

    public record ProjectRequest(String title, String description, String ownerId,
                                 int maxMembers, List<String> requiredSkills) {}

    public record MemberDto(String id, String name) {}

    public record ProjectResponse(String id, String title, String description, String ownerName,
                                  int maxMembers, Set<String> requiredSkills, List<MemberDto> members) {
        static ProjectResponse of(Project p) {
            return new ProjectResponse(p.getId(), p.getTitle(), p.getDescription(),
                    p.getOwner().getName(), p.getMaxMembers(), p.getRequiredSkills(),
                    p.getMembers().stream().map(s -> new MemberDto(s.getId(), s.getName())).toList());
        }
    }

    public record MatchDto(String studentId, String name, double score, Set<String> skills) {}

    @PostMapping
    public ProjectResponse create(@RequestBody ProjectRequest req) {
        Student owner = students.findById(req.ownerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner not found"));
        Project p = new Project(UUID.randomUUID().toString(), req.title(), req.description(),
                owner, Math.max(req.maxMembers(), 1));
        if (req.requiredSkills() != null) req.requiredSkills().forEach(p::addRequiredSkill);
        projects.save(p);
        return ProjectResponse.of(p);
    }

    @GetMapping
    public List<ProjectResponse> all() {
        return projects.findAll().stream().map(ProjectResponse::of).toList();
    }

    @GetMapping("/{id}")
    public ProjectResponse get(@PathVariable String id) {
        return ProjectResponse.of(find(id));
    }

    @GetMapping("/{id}/matches")
    public List<MatchDto> matches(@PathVariable String id, @RequestParam(defaultValue = "5") int limit) {
        Project p = find(id);
        return matching.findBestMatches(p, limit).stream()
                .map((MatchResult r) -> new MatchDto(r.getStudent().getId(), r.getStudent().getName(),
                        r.getScore(), r.getStudent().getSkills()))
                .toList();
    }

    private Project find(String id) {
        return projects.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Project not found"));
    }
}