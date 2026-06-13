package com.university.techcorp.domain;

import java.util.ArrayList;
import java.util.List;

public class Company {

    private double cash;
    private List<Employee> employees = new ArrayList<>();
    private List<Project> projects = new ArrayList<>();
    private String name;

    public Company(String name, double cash) {
        this.cash = cash;
        this.name = name;
    }

//Zarządzanie projektami i pracownikami

    public void hire(Employee e) {
        employees.add(e);
    }

    public void addProject(Project p) {
        projects.add(p);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public List<Project> getProjects() {
        return projects;
    }

//Zarządzanie pieniędzmi

    public void addCash(double amount) {
        cash += amount;
    }

    public void subtractCash(double amount) {
        cash -= amount;
    }

    public double getCash() {
        return cash;
    }

//Wypłata pensji

    public void paySalaries() {
        for (Employee e : employees) {
            subtractCash(e.getSalary());
        }
    }

//Stan Gry

    public boolean allProjectsCompleted() {
        return projects.stream().allMatch(Project::isDone);
    }
}