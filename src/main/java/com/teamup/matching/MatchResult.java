package com.teamup.matching;

import com.teamup.model.Student;

public class MatchResult {
    private final Student student;
    private final double score;

    public MatchResult(Student student, double score) {
        this.student = student;
        this.score = score;
    }

    public Student getStudent() { return student; }
    public double getScore() { return score; }

    @Override
    public String toString() {
        return student.getName() + " -> " + String.format("%.0f", score) + "%";
    }
}