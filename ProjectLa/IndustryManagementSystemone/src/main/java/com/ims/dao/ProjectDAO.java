package com.ims.dao;

import com.ims.model.Project;
import com.ims.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO {

    // 1. Create (Add new Project)
    public boolean addProject(Project proj) {
        String sql = "INSERT INTO Project (project_name, start_date, end_date, dept_id, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, proj.getProjectName());
            ps.setDate(2, proj.getStartDate());
            ps.setDate(3, proj.getEndDate());
            ps.setInt(4, proj.getDeptId());
            ps.setString(5, proj.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. Read (Get all Projects)
    public List<Project> getAllProjects() {
        List<Project> list = new ArrayList<>();
        String sql = "SELECT * FROM Project";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Project(
                    rs.getInt("project_id"), 
                    rs.getString("project_name"), 
                    rs.getDate("start_date"), 
                    rs.getDate("end_date"), 
                    rs.getInt("dept_id"), 
                    rs.getString("status")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Delete (Remove a Project)
    public boolean deleteProject(int id) {
        String sql = "DELETE FROM Project WHERE project_id=?";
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