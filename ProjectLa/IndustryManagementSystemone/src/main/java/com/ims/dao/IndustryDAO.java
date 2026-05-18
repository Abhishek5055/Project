package com.ims.dao;

import com.ims.model.Industry;
import com.ims.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IndustryDAO {
    
    // 1. Create (Add new Industry)
    public boolean addIndustry(Industry ind) {
        String sql = "INSERT INTO Industry (industry_name, location, type) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ind.getIndustryName());
            ps.setString(2, ind.getLocation());
            ps.setString(3, ind.getType());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 2. Read (Get all Industries to show in the table)
    public List<Industry> getAllIndustries() {
        List<Industry> list = new ArrayList<>();
        String sql = "SELECT * FROM Industry";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Industry(
                    rs.getInt("industry_id"), 
                    rs.getString("industry_name"),
                    rs.getString("location"), 
                    rs.getString("type")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Update (Modify existing Industry)
    public boolean updateIndustry(Industry ind) {
        String sql = "UPDATE Industry SET industry_name=?, location=?, type=? WHERE industry_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, ind.getIndustryName());
            ps.setString(2, ind.getLocation());
            ps.setString(3, ind.getType());
            ps.setInt(4, ind.getIndustryId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 4. Delete (Remove an Industry)
    public boolean deleteIndustry(int id) {
        String sql = "DELETE FROM Industry WHERE industry_id=?";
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