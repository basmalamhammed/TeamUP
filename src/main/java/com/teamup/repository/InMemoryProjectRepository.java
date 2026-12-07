package com.teamup.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.teamup.model.Project;

public class InMemoryProjectRepository implements ProjectRepository {
    private final Map<String, Project> projects = new HashMap<>();

    @Override
    public void save(Project project) {
        projects.put(project.getId(), project);
    }

    @Override
    public Optional<Project> findById(String id) {
        return Optional.ofNullable(projects.get(id));
    }

    @Override
    public List<Project> findAll() {
        return new ArrayList<>(projects.values());
    }
}