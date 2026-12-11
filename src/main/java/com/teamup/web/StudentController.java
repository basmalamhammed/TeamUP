package com.teamup.web;

import com.teamup.model.Student;
import com.teamup.repository.StudentRepository;
import com.teamup.service.SearchService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@ RestController 

    @RequestMapping("/api/students")
    public class StudentController {

        private final StudentRepository repo;
        private final SearchService search;

        public StudentController(StudentRepository repo, SearchService search) {
            this.repo = repo;
            this.search = search;
        }

        public record StudentRequest(String name, String email, List<String> skills) {
        }

        public record StudentResponse(String id, String name, String email, Set<String> skills) {
        

        static StudentResponse of(Student s) {
            return new StudentResponse(s.getId(), s.getName(), s.getEmail(), s.getSkills());
        }
    }

    @PostMapping
    public StudentResponse create(@RequestBody StudentRequest req) {
        Student s = new Student(UUID.randomUUID().toString(), req.name(), req.email());
        if (req.skills() != null) {
            req.skills().forEach(s::addSkill);
        }
        repo.save(s);
        search.indexStudent(s);
        return StudentResponse.of(s);
    }

    @GetMapping
    public List<StudentResponse> all() {
        return repo.findAll().stream().map(StudentResponse::of).toList();
    }

    @GetMapping("/search")
    public List<StudentResponse> bySkill(@RequestParam String skill) {
        return search.findBySkill(skill).stream().map(StudentResponse::of).toList();
    }
}
