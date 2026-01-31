/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;



import model.Task;
import java.text.*;
import java.util.*;
/*
 *
 * @author Admin
 */
public class TaskManager {


    private List<Task> tasks = new ArrayList<>();

    public static String getTaskTypeName(int id) {
        switch (id) {
            case 1: return "Code";
            case 2: return "Test";
            case 3: return "Design";
            case 4: return "Review";
            default: return "Unknown";
        }
    }

    public int addTask(String requirementName, String assignee, String reviewer,
                       String taskTypeIDStr, String dateStr,
                       String planFromStr, String planToStr) throws Exception {
        if (requirementName == null || requirementName.trim().isEmpty())
            throw new Exception("Requirement Name is required.");

        int taskTypeID = Integer.parseInt(taskTypeIDStr);
        if (taskTypeID < 1 || taskTypeID > 4)
            throw new Exception("TaskTypeID must be between 1 and 4.");

        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        sdf.setLenient(false);
        Date date = sdf.parse(dateStr);

        double planFrom = Double.parseDouble(planFromStr);
        double planTo = Double.parseDouble(planToStr);

        if (planFrom < 8.0 || planTo > 17.5)
            throw new Exception("Plan time must be between 8.0 and 17.5.");
        if (planFrom >= planTo)
            throw new Exception("Plan From must be less than Plan To.");
        if (!isHalfHourIncrement(planFrom) || !isHalfHourIncrement(planTo))
            throw new Exception("Time must be in 0.5 increments (8.0, 8.5, ...)");

        int maxId = 0;
        for (Task t : tasks) if (t.id > maxId) maxId = t.id;
        int newId = maxId + 1;

        Task t = new Task(newId, taskTypeID, requirementName, date,
                          planFrom, planTo, assignee, reviewer);
        tasks.add(t);
        return newId;
    }

    private boolean isHalfHourIncrement(double v) {
        double x = v * 2.0;
        return Math.abs(x - Math.round(x)) < 1e-9;
    }

    public void deleteTask(String idStr) throws Exception {
        int id = Integer.parseInt(idStr);
        Iterator<Task> it = tasks.iterator();
        while (it.hasNext()) {
            Task t = it.next();
            if (t.id == id) {
                it.remove();
                return;
            }
        }
        throw new Exception("Task with ID " + id + " not found.");
    }

    public List<Task> getDataTasks() {
        return new ArrayList<>(tasks);
    }
}


