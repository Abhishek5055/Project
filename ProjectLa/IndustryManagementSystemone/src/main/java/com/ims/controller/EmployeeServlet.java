package com.ims.controller;

import com.ims.dao.EmployeeDAO;
import com.ims.dao.DepartmentDAO;
import com.ims.model.Employee;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {
    private EmployeeDAO employeeDAO;
    private DepartmentDAO departmentDAO;

    public void init() { 
        employeeDAO = new EmployeeDAO(); 
        departmentDAO = new DepartmentDAO(); // Needed for the department dropdown
    }

    // Handles listing and deleting employees
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            employeeDAO.deleteEmployee(id);
            response.sendRedirect("EmployeeServlet?action=list");
        } else {
            // Fetch employees AND departments (for the form dropdown)
            request.setAttribute("listEmployees", employeeDAO.getAllEmployees());
            request.setAttribute("listDepartments", departmentDAO.getAllDepartments());
            request.getRequestDispatcher("employee.jsp").forward(request, response);
        }
    }

    // Handles adding a new employee
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            Employee emp = new Employee();
            emp.setName(request.getParameter("name"));
            emp.setEmail(request.getParameter("email"));
            emp.setPhone(request.getParameter("phone"));
            emp.setDeptId(Integer.parseInt(request.getParameter("dept_id")));
            emp.setRole(request.getParameter("role"));
            emp.setSalary(Double.parseDouble(request.getParameter("salary")));

            employeeDAO.addEmployee(emp);
            response.sendRedirect("EmployeeServlet?action=list");
        }
    }
}