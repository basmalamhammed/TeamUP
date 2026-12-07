package com.teamup;

import java.util.List;

import com.teamup.matching.MatchResult;
import com.teamup.matching.SkillOverlapStrategy;
import com.teamup.model.Project;
import com.teamup.model.Student;
import com.teamup.repository.InMemoryStudentRepository;
import com.teamup.repository.StudentRepository;
import com.teamup.service.MatchingService;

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

        Student ali = new Student("4", "Ali", "ali@mail.com");
        ali.addSkill("Python");

        repo.save(sara);
        repo.save(omar);
        repo.save(mona);
        repo.save(ali);

        Project project = new Project("p1", "TeamUp", "Student platform", sara, 4);
        project.addRequiredSkill("Java");
        project.addRequiredSkill("HTML");
        project.addRequiredSkill("CSS");

        MatchingService matching = new MatchingService(repo, new SkillOverlapStrategy());
        List<MatchResult> matches = matching.findBestMatches(project, 3);

        System.out.println("Best matches for " + project.getTitle() + ":");
        for (MatchResult r : matches) {
            System.out.println("  " + r);
        }
    }
}