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
    <title>Manage Projects - IMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<!-- Navigation Bar -->
<nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand" href="dashboard.jsp">⬅ Back to Dashboard</a>
        <span class="navbar-text text-white">Project Management</span>
    </div>
</nav>

<div class="container">
    <!-- Add Project Form -->
    <div class="card shadow-sm mb-4">
        <div class="card-header bg-primary text-white">
            <h5 class="mb-0">Create New Project</h5>
        </div>
        <div class="card-body">
            <form action="ProjectServlet" method="post">
                <input type="hidden" name="action" value="add">
                
                <div class="row mb-3">
                    <div class="col-md-4">
                        <label class="form-label">Project Name</label>
                        <input type="text" name="project_name" class="form-control" placeholder="e.g. Server Migration" required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Start Date</label>
                        <input type="date" name="start_date" class="form-control" required>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">End Date (Estimated)</label>
                        <input type="date" name="end_date" class="form-control" required>
                    </div>
                </div>

                <div class="row align-items-end">
                    <div class="col-md-4">
                        <label class="form-label">Handling Department</label>
                        <select name="dept_id" class="form-select" required>
                            <option value="">Select Department...</option>
                            <!-- Loop through departments -->
                            <c:forEach var="dept" items="${listDepartments}">
                                <option value="${dept.deptId}">${dept.deptName}</option>
                            </c:forEach>
                        </select>
                    </div>
                    <div class="col-md-4">
                        <label class="form-label">Status</label>
                        <select name="status" class="form-select" required>
                            <option value="Active">Active</option>
                            <option value="On Hold">On Hold</option>
                            <option value="Completed">Completed</option>
                        </select>
                    </div>
                    <div class="col-md-4">
                        <button type="submit" class="btn btn-success w-100">➕ Add Project</button>
                    </div>
                </div>
            </form>
        </div>
    </div>

    <!-- Projects Data Table -->
    <div class="card shadow-sm">
        <div class="card-body">
            <h5 class="card-title mb-3">Active & Past Projects</h5>
            <div class="table-responsive">
                <table class="table table-bordered table-hover">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Project Name</th>
                            <th>Start Date</th>
                            <th>End Date</th>
                            <th>Dept ID</th>
                            <th>Status</th>
                            <th class="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="proj" items="${listProjects}">
                            <tr>
                                <td>${proj.projectId}</td>
                                <td><strong>${proj.projectName}</strong></td>
                                <td>${proj.startDate}</td>
                                <td>${proj.endDate}</td>
                                <td>${proj.deptId}</td>
                                <td>
                                    <!-- Dynamic badge color based on status -->
                                    <span class="badge 
                                        ${proj.status == 'Active' ? 'bg-success' : ''}
                                        ${proj.status == 'Completed' ? 'bg-primary' : ''}
                                        ${proj.status == 'On Hold' ? 'bg-warning text-dark' : ''}">
                                        ${proj.status}
                                    </span>
                                </td>
                                <td class="text-center">
                                    <a href="ProjectServlet?action=delete&id=${proj.projectId}" 
                                       class="btn btn-sm btn-danger" 
                                       onclick="return confirm('Delete this project?');">
                                       🗑 Delete
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                        
                        <c:if test="${empty listProjects}">
                            <tr>
                                <td colspan="7" class="text-center text-muted">No projects found.</td>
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