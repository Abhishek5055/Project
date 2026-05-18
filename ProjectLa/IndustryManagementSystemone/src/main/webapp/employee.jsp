<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%
    if(session.getAttribute("currentUser") == null) {
        response.sendRedirect("login.jsp?err=Please login first");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Manage Employees - IMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<!-- Navigation Bar -->
<nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand" href="dashboard.jsp">⬅ Back to Dashboard</a>
        <span class="navbar-text text-white">Employee Management</span>
    </div>
</nav>

<div class="container">
    <!-- Add Employee Form -->
    <div class="card shadow-sm mb-4">
        <div class="card-header bg-primary text-white">
            <h5 class="mb-0">Add New Employee</h5>
        </div>
        <div class="card-body">
            <form action="EmployeeServlet" method="post">
                <input type="hidden" name="action" value="add">
                
                <div class="row mb-3">
                    <div class="col-md-4">
                        <label class="form-label">Full Name</label>
                        <input type="text" name="name" class="form-control" placeholder="e.g. Jane Smith" required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Email Address</label>
                        <input type="email" name="email" class="form-control" placeholder="jane@example.com" required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Phone Number</label>
                        <input type="text" name="phone" class="form-control" placeholder="123-456-7890" required>
                    </div>
                </div>

                <div class="row align-items-end">
                    <div class="col-md-4">
                        <label class="form-label">Assign to Department</label>
                        <select name="dept_id" class="form-select" required>
                            <option value="">Select Department...</option>
                            <!-- Loop through departments to populate the dropdown -->
                            <c:forEach var="dept" items="${listDepartments}">
                                <option value="${dept.deptId}">${dept.deptName}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-3">
                        <label class="form-label">Job Role</label>
                        <input type="text" name="role" class="form-control" placeholder="e.g. Developer, Analyst" required>
                    </div>
                    <div class="col-md-2">
                        <label class="form-label">Salary</label>
                        <input type="number" step="0.01" name="salary" class="form-control" placeholder="0.00" required>
                    </div>
                    <div class="col-md-3">
                        <button type="submit" class="btn btn-success w-100">➕ Add Employee</button>
                    </div>
                </div>
            </form>
        </div>
    </div>

    <!-- Employees Data Table -->
    <div class="card shadow-sm">
        <div class="card-body">
            <h5 class="card-title mb-3">Staff Directory</h5>
            <div class="table-responsive">
                <table class="table table-bordered table-hover">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Phone</th>
                            <th>Dept ID</th>
                            <th>Role</th>
                            <th>Salary ($)</th>
                            <th class="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="emp" items="${listEmployees}">
                            <tr>
                                <td>${emp.empId}</td>
                                <td><strong>${emp.name}</strong></td>
                                <td>${emp.email}</td>
                                <td>${emp.phone}</td>
                                <td>${emp.deptId}</td>
                                <td><span class="badge bg-info text-dark">${emp.role}</span></td>
                                <td>${emp.salary}</td>
                                <td class="text-center">
                                    <a href="EmployeeServlet?action=delete&id=${emp.empId}" 
                                       class="btn btn-sm btn-danger" 
                                       onclick="return confirm('Are you sure you want to remove this employee?');">
                                       🗑 Delete
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                        
                        <c:if test="${empty listEmployees}">
                            <tr>
                                <td colspan="8" class="text-center text-muted">No employees found in the system.</td>
                            </tr>
                        </c:if>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>