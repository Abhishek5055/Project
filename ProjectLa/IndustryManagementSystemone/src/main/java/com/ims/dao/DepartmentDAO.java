package com.ims.dao;

import com.ims.model.Department;
import com.ims.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepartmentDAO {

    // 1. Create (Add new Department)
    public boolean addDepartment(Department dept) {
        String sql = "INSERT INTO Department (dept_name, industry_id, manager_name) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, dept.getDeptName());
            ps.setInt(2, dept.getIndustryId());
            ps.setString(3, dept.getManagerName());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. Read (Get all Departments)
    public List<Department> getAllDepartments() {
        List<Department> list = new ArrayList<>();
        String sql = "SELECT * FROM Department";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Department(
                    rs.getInt("dept_id"), 
                    rs.getString("dept_name"),
                    rs.getInt("industry_id"), 
                    rs.getString("manager_name")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Delete (Remove a Department)
    public boolean deleteDepartment(int id) {
        String sql = "DELETE FROM Department WHERE dept_id=?";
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