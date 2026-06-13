package com.university.techcorp.domain;

import java.util.List;

public class Project {

    private String name;
    private int progress = 0;
    private int requiredWork;

    public Project(String name, int requiredWork) {
        this.name = name;
        this.requiredWork = requiredWork;
    }

    public void workOneTurn(List<Employee> employees) {
        for (Employee e : employees) {
            progress += e.work();
        }
    }

    public int getProgress() {
        return progress;
    }

    public String getName() {
        return name;
    }

    public int getRequiredWork() {
        return requiredWork;
    }

    public boolean isDone() {
        return progress >= requiredWork;
    }
}