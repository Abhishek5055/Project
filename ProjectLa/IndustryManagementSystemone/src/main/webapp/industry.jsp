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
    <title>Manage Industries - IMS</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">

<!-- Navigation Bar -->
<nav class="navbar navbar-dark bg-dark mb-4">
    <div class="container">
        <a class="navbar-brand" href="dashboard.jsp">⬅ Back to Dashboard</a>
        <span class="navbar-text text-white">Industry Management</span>
    </div>
</nav>

<div class="container">
    <!-- Add Industry Form -->
    <div class="card shadow-sm mb-4">
        <div class="card-header bg-primary text-white">
            <h5 class="mb-0">Add New Industry</h5>
        </div>
        <div class="card-body">
            <form action="IndustryServlet" method="post" class="row g-3 align-items-end">
                <input type="hidden" name="action" value="add">
                
                <div class="col-md-3">
                    <label class="form-label">Industry Name</label>
                    <input type="text" name="industry_name" class="form-control" placeholder="e.g. Tata Motors" required>
                </div>
                
                <div class="col-md-3">
                    <label class="form-label">Location</label>
                    <input type="text" name="location" class="form-control" placeholder="City/State" required>
                </div>
                
                <div class="col-md-3">
                    <label class="form-label">Type</label>
                    <select name="type" class="form-select" required>
                        <option value="">Select Type...</option>
                        <option value="Manufacturing">Manufacturing</option>
                        <option value="IT">IT</option>
                        <option value="Service">Service</option>
                    </select>
                </div>
                
                <div class="col-md-3">
                    <button type="submit" class="btn btn-success w-100">➕ Add Industry</button>
                </div>
            </form>
        </div>
    </div>

    <!-- Industries Data Table -->
    <div class="card shadow-sm">
        <div class="card-body">
            <h5 class="card-title mb-3">Registered Industries</h5>
            <div class="table-responsive">
                <table class="table table-bordered table-hover">
                    <thead class="table-dark">
                        <tr>
                            <th>ID</th>
                            <th>Industry Name</th>
                            <th>Location</th>
                            <th>Type</th>
                            <th class="text-center">Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <!-- Loop through the list of industries passed from the Servlet -->
                        <c:forEach var="ind" items="${listIndustries}">
                            <tr>
                                <td>${ind.industryId}</td>
                                <td>${ind.industryName}</td>
                                <td>${ind.location}</td>
                                <td><span class="badge bg-secondary">${ind.type}</span></td>
                                <td class="text-center">
                                    <a href="IndustryServlet?action=delete&id=${ind.industryId}" 
                                       class="btn btn-sm btn-danger" 
                                       onclick="return confirm('Are you sure you want to delete this industry?');">
                                       🗑 Delete
                                    </a>
                                </td>
                            </tr>
                        </c:forEach>
                        
                        <!-- Show message if table is empty -->
                        <c:if test="${empty listIndustries}">
                            <tr>
                                <td colspan="5" class="text-center text-muted">No industries found. Add one above!</td>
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