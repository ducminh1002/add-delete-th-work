/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author Admin
 */


import controller.TaskManager;
import model.Task;
import java.text.SimpleDateFormat;
import java.util.*;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TaskManager tm = new TaskManager();

        while (true) {
            System.out.println("\n========= Task program =========");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Display Task");
            System.out.println("4. Exit");
            System.out.print("Select option: ");
            String option = sc.nextLine().trim();

            try {
                if (option.equals("1")) {
                    System.out.println("------------Add Task---------------");
                    System.out.print("Requirement Name: ");
                    String req = sc.nextLine().trim();
                    System.out.print("Task Type (1-Code,2-Test,3-Design,4-Review): ");
                    String type = sc.nextLine().trim();
                    System.out.print("Date (dd-MM-yyyy): ");
                    String date = sc.nextLine().trim();
                    System.out.print("From (e.g. 8.0, 8.5,...17.5): ");
                    String pf = sc.nextLine().trim();
                    System.out.print("To (e.g. 9.0,...): ");
                    String pt = sc.nextLine().trim();
                    System.out.print("Assignee: ");
                    String assignee = sc.nextLine().trim();
                    System.out.print("Reviewer: ");
                    String reviewer = sc.nextLine().trim();

                    int id = tm.addTask(req, assignee, reviewer, type, date, pf, pt);
                    System.out.println("Added task with ID: " + id);

                } else if (option.equals("2")) {
                    System.out.println("---------Del Task------");
                    System.out.print("ID: ");
                    String idStr = sc.nextLine().trim();
                    tm.deleteTask(idStr);
                    System.out.println("Deleted task id " + idStr);

                } else if (option.equals("3")) {
                    System.out.println("----------------------------------------- Task ---------------------------------------");
                    System.out.printf("%-3s %-20s %-10s %-12s %-10s %-12s %-12s%n",
                            "ID", "Name", "Task Type", "Date", "From", "To", "Reviewer");

                    List<Task> list = tm.getDataTasks();
                    list.sort(Comparator.comparingInt(a -> a.id));
                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                    for (Task t : list) {
                        System.out.printf("%-3d %-20s %-10s %-12s %-10.1f %-12.1f %-12s%n",
                                t.id, t.requirementName,
                                TaskManager.getTaskTypeName(t.taskTypeID),
                                sdf.format(t.date), t.planFrom, t.planTo, t.reviewer);
                    }

                } else if (option.equals("4")) {
                    System.out.println("Bye!");
                    sc.close();
                    break;
                } else {
                    System.out.println("Invalid option. Choose 1-4.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
