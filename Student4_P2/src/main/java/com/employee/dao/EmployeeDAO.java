package com.employee.dao;

import com.employee.db.DBConnection;
import com.employee.model.Employee;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

// all SQL for the employee table stays in this class
public class EmployeeDAO {

    public void add(Employee e) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO employee (name, department, salary) VALUES (?, ?, ?)")) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setDouble(3, e.getSalary());
            ps.executeUpdate();
        }
    }

    // sends all inserts to MySQL in one round trip
    public int addBatch(List<Employee> employees) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("INSERT INTO employee (name, department, salary) VALUES (?, ?, ?)")) {
            for (Employee e : employees) {
                ps.setString(1, e.getName());
                ps.setString(2, e.getDepartment());
                ps.setDouble(3, e.getSalary());
                ps.addBatch();
            }
            return ps.executeBatch().length;
        }
    }

    public List<Employee> findAll() throws SQLException {
        List<Employee> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM employee ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(toEmployee(rs));
        }
        return list;
    }

    public Employee findById(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM employee WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? toEmployee(rs) : null;
            }
        }
    }

    public int update(Employee e) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("UPDATE employee SET name = ?, department = ?, salary = ? WHERE id = ?")) {
            ps.setString(1, e.getName());
            ps.setString(2, e.getDepartment());
            ps.setDouble(3, e.getSalary());
            ps.setInt(4, e.getId());
            return ps.executeUpdate();
        }
    }

    public int delete(int id) throws SQLException {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement("DELETE FROM employee WHERE id = ?")) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    private Employee toEmployee(ResultSet rs) throws SQLException {
        return new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("department"), rs.getDouble("salary"));
    }
}
