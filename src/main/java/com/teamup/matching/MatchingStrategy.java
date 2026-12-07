package com.teamup.matching;

import com.teamup.model.Project;
import com.teamup.model.Student;

public interface MatchingStrategy {
    
    double score(Student student, Project project);
}