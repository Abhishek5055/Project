package com.ims.controller;

import com.ims.dao.IndustryDAO;
import com.ims.model.Industry;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/IndustryServlet")
public class IndustryServlet extends HttpServlet {
    private IndustryDAO industryDAO;

    public void init() { 
        industryDAO = new IndustryDAO(); 
    }

    // Handles listing and deleting industries
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        if ("delete".equals(action)) {
            int id = Integer.parseInt(request.getParameter("id"));
            industryDAO.deleteIndustry(id);
            response.sendRedirect("IndustryServlet?action=list");
        } else {
            // Fetch all industries and send them to the JSP
            request.setAttribute("listIndustries", industryDAO.getAllIndustries());
            request.getRequestDispatcher("industry.jsp").forward(request, response);
        }
    }

    // Handles adding a new industry
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            Industry ind = new Industry();
            ind.setIndustryName(request.getParameter("industry_name"));
            ind.setLocation(request.getParameter("location"));
            ind.setType(request.getParameter("type"));

            industryDAO.addIndustry(ind);
            response.sendRedirect("IndustryServlet?action=list");
        }
    }
}