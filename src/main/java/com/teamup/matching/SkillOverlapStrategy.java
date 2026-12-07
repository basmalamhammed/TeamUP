package com.teamup.matching;

import java.util.HashSet;
import java.util.Set;

import com.teamup.model.Project;
import com.teamup.model.Student;

public class SkillOverlapStrategy implements MatchingStrategy {

    @Override
    public double score(Student student, Project project) {
        Set<String> required = project.getRequiredSkills();
        if (required.isEmpty()) return 0;

        Set<String> common = new HashSet<>(student.getSkills());
        common.retainAll(required); // التقاطع

        return (common.size() * 100.0) / required.size();
    }
}