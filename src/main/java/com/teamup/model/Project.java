package com.teamup.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Project {
    private final String id;
    private String title;
    private String description;
    private final Student owner;
    private final int maxMembers;
    private final Set<String> requiredSkills = new HashSet<>();
    private final List<Student> members = new ArrayList<>();

    public Project(String id, String title, String description, Student owner, int maxMembers) {
        this.id = Objects.requireNonNull(id);
        this.title = title;
        this.description = description;
        this.owner = owner;
        this.maxMembers = maxMembers;
        this.members.add(owner); // صاحب المشروع أول عضو
    }

    public void addRequiredSkill(String skill) {
        requiredSkills.add(skill.trim().toLowerCase());
    }

    public boolean isFull() {
        return members.size() >= maxMembers;
    }

    // synchronized عشان لو اتنين قبلوا في نفس اللحظة ميتعدّاش الحد الأقصى
    public synchronized boolean addMember(Student student) {
        if (isFull() || members.contains(student)) return false;
        members.add(student);
        return true;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Student getOwner() { return owner; }
    public int getMaxMembers() { return maxMembers; }
    public Set<String> getRequiredSkills() { return new HashSet<>(requiredSkills); }
    public List<Student> getMembers() { return Collections.unmodifiableList(members); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Project)) return false;
        return id.equals(((Project) o).id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}