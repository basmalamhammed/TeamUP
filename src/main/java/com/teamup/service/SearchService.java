package com.teamup.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.teamup.model.Student;
import com.teamup.repository.StudentRepository;

public class SearchService {
    private final StudentRepository studentRepository; 
    private final Map<String, Set<Student>> skillIndex = new HashMap<>();

    public SearchService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

   
    public void rebuildIndex() {
        skillIndex.clear();
        for (Student student : studentRepository.findAll()) {
            indexStudent(student);
        }
    }

    public void indexStudent(Student student) {
        for (String skill : student.getSkills()) {
            skillIndex.computeIfAbsent(skill, k -> new HashSet<>()).add(student);
        }
    }


    public Set<Student> findBySkill(String skill) {
        Set<Student> result = skillIndex.get(skill.trim().toLowerCase());
        return result == null ? new HashSet<>() : new HashSet<>(result);
    }

    
    public Set<Student> findByAllSkills(Set<String> skills) {
        Set<Student> result = null;
        for (String skill : skills) {
            Set<Student> found = findBySkill(skill);
            if (result == null) {
                result = found;
            } else {
                result.retainAll(found); 
            }
        }
        return result == null ? new HashSet<>() : result;
    }
}