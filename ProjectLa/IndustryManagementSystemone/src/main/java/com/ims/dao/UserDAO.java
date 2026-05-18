package com.ims.dao;

import com.ims.model.User;
import com.ims.util.DBConnection;
import java.sql.*;

public class UserDAO {
    
    // Method to register a new user
    public boolean registerUser(User user) {
        String sql = "INSERT INTO User (name, email, password, role, phone) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword()); 
            ps.setString(4, user.getRole());
            ps.setString(5, user.getPhone());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // Method to authenticate user during login
    public User authenticateUser(String email, String password) {
        String sql = "SELECT * FROM User WHERE email = ? AND password = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getInt("user_id"), 
                    rs.getString("name"), 
                    rs.getString("email"), 
                    rs.getString("password"), 
                    rs.getString("role"), 
                    rs.getString("phone")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // Return null if login fails
    }
}