package com.university.techcorp.domain;

public abstract class Employee {

    protected double salary;

    public double getSalary() {
        return salary;
    }

    public abstract int work();
}