<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register - Industry Management System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex align-items-center py-5">

<div class="container" style="max-width: 500px;">
    <div class="card shadow-sm p-4">
        <h3 class="text-center mb-4">Create an Account</h3>
        
        <!-- Display Error Messages -->
        <% if(request.getParameter("err") != null) { %>
            <div class="alert alert-danger text-center"><%= request.getParameter("err") %></div>
        <% } %>

        <!-- Registration Form -->
        <form action="AuthServlet" method="post">
            <input type="hidden" name="action" value="register">
            
            <div class="mb-3">
                <label class="form-label">Full Name</label>
                <input type="text" name="name" class="form-control" required>
            </div>
            
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" required>
            </div>
            
            <div class="row">
                <div class="col-md-6 mb-3">
                    <label class="form-label">Password</label>
                    <input type="password" name="password" class="form-control" required>
                </div>
                <div class="col-md-6 mb-3">
                    <label class="form-label">Confirm Password</label>
                    <input type="password" name="confirm_password" class="form-control" required>
                </div>
            </div>

            <div class="mb-3">
                <label class="form-label">Phone Number</label>
                <input type="text" name="phone" class="form-control" required>
            </div>

            <div class="mb-4">
                <label class="form-label">Role</label>
                <select name="role" class="form-select" required>
                    <option value="Admin">Admin</option>
                    <option value="Employee">Employee</option>
                </select>
            </div>
            
            <button type="submit" class="btn btn-success w-100 mb-3">Register</button>
            
            <div class="text-center">
                <span>Already have an account? </span>
                <a href="login.jsp" class="text-decoration-none">Login Here</a>
            </div>
        </form>
    </div>
</div>

</body>
</html>