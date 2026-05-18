package com.ims.controller;

import com.ims.dao.ProjectDAO;
import com.ims.dao.DepartmentDAO;
import com.ims.model.Project;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.Date;

@WebServlet("/ProjectServlet")
public class ProjectServlet extends HttpServlet {
    private ProjectDAO projectDAO;
    private DepartmentDAO departmentDAO;

    public void init() { 
        projectDAO = new ProjectDAO(); 
        departmentDAO = new DepartmentDAO(); // Needed for the department dropdown
    }

    // Handles listing and deleting projects
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            projectDAO.deleteProject(id);
            response.sendRedirect("ProjectServlet?action=list");
        } else {
            // Fetch projects AND departments (for the form dropdown)
            request.setAttribute("listProjects", projectDAO.getAllProjects());
            request.setAttribute("listDepartments", departmentDAO.getAllDepartments());
            request.getRequestDispatcher("project.jsp").forward(request, response);
        }
    }

    // Handles adding a new project
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            Project proj = new Project();
            proj.setProjectName(request.getParameter("project_name"));
            
            // Convert HTML Date string to java.sql.Date
            proj.setStartDate(Date.valueOf(request.getParameter("start_date"))); 
            proj.setEndDate(Date.valueOf(request.getParameter("end_date")));
            
            proj.setDeptId(Integer.parseInt(request.getParameter("dept_id")));
            proj.setStatus(request.getParameter("status"));

            projectDAO.addProject(proj);
            response.sendRedirect("ProjectServlet?action=list");
        }
    }
}