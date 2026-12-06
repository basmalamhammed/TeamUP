package com.teamup.model;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Student {
    private final String id;
    private String name;
    private String email;
    private final Set<String> skills = new HashSet<>();

    public Student(String id, String name, String email) {
        this.id = Objects.requireNonNull(id);
        this.name = name;
        this.email = email;
    }

    public void addSkill(String skill) {
        skills.add(skill.trim().toLowerCase());
    }

    public void removeSkill(String skill) {
        skills.remove(skill.trim().toLowerCase());
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }

    // نرجّع نسخة عشان محدش من بره يعدّل الـ Set الأصلي (Encapsulation)
    public Set<String> getSkills() { return new HashSet<>(skills); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Student)) return false;
        return id.equals(((Student) o).id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() {
        return name + " " + skills;
    }
}