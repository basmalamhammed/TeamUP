package com.teamup;

import java.util.Set;

import com.teamup.model.Student;
import com.teamup.repository.InMemoryStudentRepository;
import com.teamup.repository.StudentRepository;
import com.teamup.service.SearchService;

public class Main {
    public static void main(String[] args) {
        StudentRepository repo = new InMemoryStudentRepository();

        Student sara = new Student("1", "Sara", "sara@mail.com");
        sara.addSkill("Java");
        sara.addSkill("SQL");

        Student omar = new Student("2", "Omar", "omar@mail.com");
        omar.addSkill("Java");
        omar.addSkill("HTML");
        omar.addSkill("CSS");

        Student mona = new Student("3", "Mona", "mona@mail.com");
        mona.addSkill("HTML");
        mona.addSkill("CSS");

        repo.save(sara);
        repo.save(omar);
        repo.save(mona);

        SearchService search = new SearchService(repo);
        search.rebuildIndex();

        System.out.println("Java: " + search.findBySkill("java"));
        System.out.println("HTML + CSS: " + search.findByAllSkills(Set.of("html", "css")));
        System.out.println("Python: " + search.findBySkill("python"));
    }
}