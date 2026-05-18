package com.ims.controller;

import com.ims.dao.UserDAO;
import com.ims.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.regex.Pattern;

@WebServlet("/AuthServlet")
public class AuthServlet extends HttpServlet {
    private UserDAO userDAO;

    public void init() { 
        userDAO = new UserDAO(); 
    }

    // Handles Registration and Login (POST requests)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("register".equals(action)) {
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String confirmPassword = request.getParameter("confirm_password");
            String role = request.getParameter("role");
            String phone = request.getParameter("phone");

            // Server-Side Validations
            if (!password.equals(confirmPassword)) {
                response.sendRedirect("register.jsp?err=Passwords do not match");
                return;
            }
            if (password.length() < 6) {
                response.sendRedirect("register.jsp?err=Password must be at least 6 characters");
                return;
            }
            String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
            if (!Pattern.compile(emailRegex).matcher(email).matches()) {
                response.sendRedirect("register.jsp?err=Invalid Email Format");
                return;
            }

            // Save User
            User user = new User(0, name, email, password, role, phone);
            if (userDAO.registerUser(user)) {
                response.sendRedirect("login.jsp?msg=Registered Successfully. Please Login.");
            } else {
                response.sendRedirect("register.jsp?err=Registration Failed. Email might already exist.");
            }
        } 
        else if ("login".equals(action)) {
            User user = userDAO.authenticateUser(request.getParameter("email"), request.getParameter("password"));
            if (user != null) {
                // Create Session
                HttpSession session = request.getSession();
                session.setAttribute("currentUser", user);
                response.sendRedirect("dashboard.jsp");
            } else {
                response.sendRedirect("login.jsp?err=Invalid Credentials");
            }
        }
    }

    // Handles Logout (GET requests)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if ("logout".equals(action)) {
            HttpSession session = request.getSession();
            session.invalidate(); // Destroy session
            response.sendRedirect("login.jsp?msg=Logged out successfully");
        }
    }
}