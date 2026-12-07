package com.teamup.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.teamup.model.Student;
import com.teamup.repository.StudentRepository;

public class SearchService {
    private final StudentRepository studentRepository; // يعتمد على interface مش implementation (DIP)
    private final Map<String, Set<Student>> skillIndex = new HashMap<>();

    public SearchService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // نبني الفهرس من كل الطلاب
    public void rebuildIndex() {
        skillIndex.clear();
        for (Student student : studentRepository.findAll()) {
            indexStudent(student);
        }
    }

    // نضيف طالب واحد للفهرس
    public void indexStudent(Student student) {
        for (String skill : student.getSkills()) {
            skillIndex.computeIfAbsent(skill, k -> new HashSet<>()).add(student);
        }
    }

    // بحث عن Skill واحدة
    public Set<Student> findBySkill(String skill) {
        Set<Student> result = skillIndex.get(skill.trim().toLowerCase());
        return result == null ? new HashSet<>() : new HashSet<>(result);
    }

    // طلاب عندهم كل المهارات دي (تقاطع)
    public Set<Student> findByAllSkills(Set<String> skills) {
        Set<Student> result = null;
        for (String skill : skills) {
            Set<Student> found = findBySkill(skill);
            if (result == null) {
                result = found;
            } else {
                result.retainAll(found); // التقاطع
            }
        }
        return result == null ? new HashSet<>() : result;
    }
}