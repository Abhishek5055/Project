<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%
// Session Security Check: Kick user back to login if session is null
if (session.getAttribute("currentUser") == null) {
	response.sendRedirect("login.jsp?err=Please login first");
	return;
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Dashboard - Industry Management System</title>
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>
<body class="bg-light">

	<!-- Navigation Bar -->
	<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
		<div class="container">
			<a class="navbar-brand" href="dashboard.jsp">IMS Dashboard</a>
			<div class="navbar-nav ms-auto">
				<!-- Dynamically pull the logged-in user's name and role -->
				<span class="nav-item nav-link text-white me-3">Welcome,
					${currentUser.name} (${currentUser.role})</span> <a
					class="nav-link text-danger" href="AuthServlet?action=logout">Logout</a>
			</div>
		</div>
	</nav>

	<!-- Main Content -->
	<div class="container mt-5">
		<h2 class="mb-4">System Modules</h2>
		<div class="row g-4">

			<!-- Industry Card -->
			<div class="col-md-3">
				<div class="card shadow-sm text-center p-4">
					<h5>🏭 Industries</h5>
					<p class="text-muted small">Manage industry sectors</p>
					<a href="IndustryServlet?action=list"
						class="btn btn-outline-primary w-100">Go to Module</a>
				</div>
			</div>

			<!-- Department Card -->
			<div class="col-md-3">
				<div class="card shadow-sm text-center p-4">
					<h5>🏢 Departments</h5>
					<p class="text-muted small">Manage departments</p>
					<a href="DepartmentServlet?action=list"
						class="btn btn-outline-primary w-100">Go to Module</a>
				</div>
			</div>

			<!-- Employee Card -->
			<div class="col-md-3">
				<div class="card shadow-sm text-center p-4">
					<h5>👥 Employees</h5>
					<p class="text-muted small">Manage staff and roles</p>
					<a href="EmployeeServlet?action=list"
						class="btn btn-outline-primary w-100">Go to Module</a>
				</div>
			</div>

			<!-- Project Card -->
			<div class="col-md-3">
				<div class="card shadow-sm text-center p-4">
					<h5>📊 Projects</h5>
					<p class="text-muted small">Track active projects</p>
					<a href="ProjectServlet?action=list"
						class="btn btn-outline-primary w-100">Go to Module</a>
				</div>
			</div>

		</div>
	</div>

	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"
		type="text/javascript"></script>
</body>
</html>