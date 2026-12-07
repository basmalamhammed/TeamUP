package com.teamup.service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import com.teamup.matching.MatchResult;
import com.teamup.matching.MatchingStrategy;
import com.teamup.model.Project;
import com.teamup.model.Student;
import com.teamup.repository.StudentRepository;

public class MatchingService {
    private final StudentRepository studentRepository;
    private MatchingStrategy strategy;

    public MatchingService(StudentRepository studentRepository, MatchingStrategy strategy) {
        this.studentRepository = studentRepository;
        this.strategy = strategy;
    }

    public void setStrategy(MatchingStrategy strategy) {
        this.strategy = strategy;
    }

    public List<MatchResult> findBestMatches(Project project, int limit) {
        List<MatchResult> results = new ArrayList<>();

        for (Student student : studentRepository.findAll()) {
            if (project.getMembers().contains(student)) continue; // نستبعد الأعضاء الحاليين

            double score = strategy.score(student, project);
            if (score > 0) {
                results.add(new MatchResult(student, score));
            }
        }

        results.sort(Comparator.comparingDouble(MatchResult::getScore).reversed());

        return results.size() > limit ? new ArrayList<>(results.subList(0, limit)) : results;
    }
}