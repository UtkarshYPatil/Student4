package com.employee.model;

public class Employee {
    private int id;
    private String name;
    private String department;
    private double salary;

    public Employee(int id, String name, String department, double salary) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department is required");
        if (salary <= 0) throw new IllegalArgumentException("Salary must be greater than 0");
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public double getSalary() { return salary; }

    @Override
    public String toString() {
        return String.format("%-4d %-20s %-12s %10.2f", id, name, department, salary);
    }
}
