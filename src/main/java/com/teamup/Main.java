package com.teamup;

import com.teamup.model.*;

public class Main {
    public static void main(String[] args) {
        Student sara = new Student("1", "Sara", "sara@mail.com");
        sara.addSkill("Java");
        sara.addSkill("SQL");
        sara.addSkill("java"); // مش هتتكرر لأنه HashSet

        Project p = new Project("p1", "TeamUp", "Student platform", sara, 3);
        p.addRequiredSkill("Java");
        p.addRequiredSkill("HTML");

        System.out.println(sara);               // Sara [java, sql]
        System.out.println(p.getMembers());     // [Sara [java, sql]]
        System.out.println(p.isFull());         // false
    }
}