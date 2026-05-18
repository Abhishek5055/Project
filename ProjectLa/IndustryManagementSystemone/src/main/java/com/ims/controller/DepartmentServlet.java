package com.ims.controller;

import com.ims.dao.DepartmentDAO;
import com.ims.dao.IndustryDAO;
import com.ims.model.Department;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/DepartmentServlet")
public class DepartmentServlet extends HttpServlet {
    private DepartmentDAO departmentDAO;
    private IndustryDAO industryDAO;

    public void init() { 
        departmentDAO = new DepartmentDAO(); 
        industryDAO = new IndustryDAO();
    }

    // Handles listing and deleting departments
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            departmentDAO.deleteDepartment(id);
            response.sendRedirect("DepartmentServlet?action=list");
        } else {
            // Fetch departments AND industries (for the dropdown in the form)
            request.setAttribute("listDepartments", departmentDAO.getAllDepartments());
            request.setAttribute("listIndustries", industryDAO.getAllIndustries()); 
            request.getRequestDispatcher("department.jsp").forward(request, response);
        }
    }

    // Handles adding a new department
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            Department dept = new Department();
            dept.setDeptName(request.getParameter("dept_name"));
            dept.setIndustryId(Integer.parseInt(request.getParameter("industry_id")));
            dept.setManagerName(request.getParameter("manager_name"));

            departmentDAO.addDepartment(dept);
            response.sendRedirect("DepartmentServlet?action=list");
        }
    }
}