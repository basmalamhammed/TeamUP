package com.teamup.repository;

import java.util.List;
import java.util.Optional;

import com.teamup.model.Student;

public interface StudentRepository {

    void save(Student student);

    Optional<Student> findById(String id);

    List<Student> findAll();
}
