package com.teamup.repository;

import java.util.List;
import java.util.Optional;

import com.teamup.model.Project;

public interface ProjectRepository {
    void save(Project project);
    Optional<Project> findById(String id);
    List<Project> findAll();
}