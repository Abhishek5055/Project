package com.ims.model;

import java.sql.Date;

public class Project {
    private int projectId;
    private String projectName;
    private Date startDate;
    private Date endDate;
    private int deptId; // Foreign key from Department table
    private String status;

    // Default Constructor
    public Project() {}

    // Parameterized Constructor
    public Project(int projectId, String projectName, Date startDate, Date endDate, int deptId, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.deptId = deptId;
        this.status = status;
    }

    // Getters and Setters
    public int getProjectId() { return projectId; }
    public void setProjectId(int projectId) { this.projectId = projectId; }
    
    public String getProjectName() { return projectName; }
    public void setProjectName(String projectName) { this.projectName = projectName; }
    
    public Date getStartDate() { return startDate; }
    public void setStartDate(Date startDate) { this.startDate = startDate; }
    
    public Date getEndDate() { return endDate; }
    public void setEndDate(Date endDate) { this.endDate = endDate; }
    
    public int getDeptId() { return deptId; }
    public void setDeptId(int deptId) { this.deptId = deptId; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}