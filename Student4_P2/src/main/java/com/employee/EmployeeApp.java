package com.employee;

import com.employee.dao.EmployeeDAO;
import com.employee.model.Employee;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class EmployeeApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final EmployeeDAO dao = new EmployeeDAO();

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== Employee Management =====");
            System.out.println("1. Add employee");
            System.out.println("2. List employees");
            System.out.println("3. Find employee by ID");
            System.out.println("4. Update employee");
            System.out.println("5. Delete employee");
            System.out.println("6. Add multiple employees (batch)");
            System.out.println("7. Exit");
            System.out.print("Choice: ");

            try {
                switch (sc.nextLine().trim()) {
                    case "1" -> {
                        dao.add(readEmployee(0));
                        System.out.println("Employee added.");
                    }
                    case "2" -> list();
                    case "3" -> {
                        Employee e = dao.findById(readInt("Employee ID: "));
                        System.out.println(e == null ? "Employee not found." : e);
                    }
                    case "4" -> {
                        int id = readInt("Employee ID: ");
                        if (dao.findById(id) == null) {
                            System.out.println("Employee not found.");
                        } else {
                            dao.update(readEmployee(id));
                            System.out.println("Employee updated.");
                        }
                    }
                    case "5" -> {
                        int rows = dao.delete(readInt("Employee ID: "));
                        System.out.println(rows > 0 ? "Employee deleted." : "Employee not found.");
                    }
                    case "6" -> batch();
                    case "7" -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid data: " + e.getMessage());
            } catch (SQLException e) {
                System.out.println("Database error: " + e.getMessage());
            }
        }
    }

    private static void list() throws SQLException {
        List<Employee> list = dao.findAll();
        if (list.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.printf("%-4s %-20s %-12s %10s%n", "ID", "Name", "Department", "Salary");
        for (Employee e : list) System.out.println(e);
    }

    private static void batch() throws SQLException {
        int count = readInt("How many employees? ");
        List<Employee> employees = new ArrayList<>();
        for (int i = 1; i <= count; i++) {
            System.out.println("Employee " + i + ":");
            employees.add(readEmployee(0));
        }
        System.out.println(dao.addBatch(employees) + " employee(s) inserted using batch.");
    }

    // the Employee constructor validates the values
    private static Employee readEmployee(int id) {
        System.out.print("Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Department: ");
        String dept = sc.nextLine().trim();
        double salary = readDouble("Salary: ");
        return new Employee(id, name, dept, salary);
    }

    private static int readInt(String label) {
        while (true) {
            System.out.print(label);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String label) {
        while (true) {
            System.out.print(label);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
