package com.ims.dao;

import com.ims.model.Employee;
import com.ims.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // 1. Create (Add new Employee)
    public boolean addEmployee(Employee emp) {
        String sql = "INSERT INTO Employee (name, email, phone, dept_id, role, salary) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getName());
            ps.setString(2, emp.getEmail());
            ps.setString(3, emp.getPhone());
            ps.setInt(4, emp.getDeptId());
            ps.setString(5, emp.getRole());
            ps.setDouble(6, emp.getSalary());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. Read (Get all Employees)
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM Employee";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Employee(
                    rs.getInt("emp_id"), 
                    rs.getString("name"), 
                    rs.getString("email"),
                    rs.getString("phone"), 
                    rs.getInt("dept_id"), 
                    rs.getString("role"), 
                    rs.getDouble("salary")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Delete (Remove an Employee)
    public boolean deleteEmployee(int id) {
        String sql = "DELETE FROM Employee WHERE emp_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}