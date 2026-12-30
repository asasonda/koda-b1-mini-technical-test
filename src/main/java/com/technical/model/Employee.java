
// QUESTION 2

package com.technical.model;

public abstract class Employee {
    private String employeeName;

    public Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    public abstract long calculateSalary();
}
