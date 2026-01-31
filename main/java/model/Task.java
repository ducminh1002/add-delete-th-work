/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;
import java.util.Date;

/**
 *
 * @author Admin
 */
public class Task {
    public String TaskTypeID;
    public String RequirementName;
    public Date date;
    public double PlanFrom;
    public double PlanTo;
    private String Assignee;
    private String Reviewer;

    public Task(String TaskTypeID, String RequirementName, Date date, double PlanFrom, double PlanTo, String Assignee, String Reviewer) {
        this.TaskTypeID = TaskTypeID;
        this.RequirementName = RequirementName;
        this.date = date;
        this.PlanFrom = PlanFrom;
        this.PlanTo = PlanTo;
        this.Assignee = Assignee;
        this.Reviewer = Reviewer;
    }

    public String getTaskTypeID() {
        return TaskTypeID;
    }

    public String getRequirementName() {
        return RequirementName;
    }

    public Date getDate() {
        return date;
    }

    public double getPlanFrom() {
        return PlanFrom;
    }

    public double getPlanTo() {
        return PlanTo;
    }

    public String getAssignee() {
        return Assignee;
    }

    public String getReviewer() {
        return Reviewer;
    }

    
    
    
    
}
