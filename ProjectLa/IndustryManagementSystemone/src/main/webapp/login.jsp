<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login - Industry Management System</title>
    <!-- Include Bootstrap for styling -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light d-flex align-items-center" style="height: 100vh;">

<div class="container" style="max-width: 400px;">
    <div class="card shadow-sm p-4">
        <h3 class="text-center mb-4">IMS Login</h3>
        
        <!-- Display Success or Error Messages -->
        <% if(request.getParameter("err") != null) { %>
            <div class="alert alert-danger text-center"><%= request.getParameter("err") %></div>
        <% } %>
        <% if(request.getParameter("msg") != null) { %>
            <div class="alert alert-success text-center"><%= request.getParameter("msg") %></div>
        <% } %>

        <!-- Login Form -->
        <form action="AuthServlet" method="post">
            <input type="hidden" name="action" value="login">
            
            <div class="mb-3">
                <label class="form-label">Email</label>
                <input type="email" name="email" class="form-control" placeholder="Enter your email" required>
            </div>
            
            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control" placeholder="Enter your password" required>
            </div>
            
            <button type="submit" class="btn btn-primary w-100 mb-3">Login</button>
            
            <div class="text-center">
                <span>Don't have an account? </span>
                <a href="register.jsp" class="text-decoration-none">Register Here</a>
            </div>
        </form>
    </div>
</div>

</body>
</html>