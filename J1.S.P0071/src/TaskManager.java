/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * @author vumin
 */
public class TaskManager {
    private final ArrayList<Task> tasks = new ArrayList<>();
    private int nextId = 1;
    private final Scanner sc = new Scanner(System.in);
    
    public void addTask() {
        System.out.println("=== Add Task ===");
        String requirementName = input("Requirement Name");
        String taskTypeID = chooseTaskType();
        String date = input("Date (dd-MM-yyyy)");
        double planFrom = inputDouble("Plan From ");
        double planTo = inputDouble("Plan To");
        
        if (planFrom >= planTo || planFrom < 8.0 || planTo > 17.5) {
            System.out.println("Invalid time range.\n");
            return;
        }
        String assignee = input("Assignee");
        String reviewer = input("Reviewer");
        
        Task task = new Task(nextId++, taskTypeID, requirementName, date, planFrom, planTo, assignee, reviewer);
        tasks.add(task);
        System.out.println("Task added successfully.\n");
    }
    
    public void deleteTask() {
        System.out.println("=== Delete Task ===");
        int id = inputInt("Enter Task ID to delete");
        Task found = null;
        
        for (Task t : tasks) {
            if (t.getId() == id) {
                found = t;
                break;
            }
        }    
        
        if (found != null) {
            tasks.remove(found);
            System.out.println("Task delete successfully.\n");
        } else {
            System.out.println("Task not found.\n");
        }
    }
    
    public void showTask() {
        System.out.println("=== Task List ===");
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.\n");
            return;
        }
        
        System.out.printf("%-4s %-10s %-8s %-12s %-6s %-6s %-10s %-10s %-8s\n", "ID", "Name", "Type", "Date", "From", "To", "Assignee", "Reviewer", "Time");
        
        for (Task t : tasks) {
            System.out.printf("%-4d %-10s %-8s %-12s %-6s %-6s %-10s %-10s %-8.1f\n", t.getId(), t.getRequirementName().trim(), t.getTaskTypeID().trim(), t.getDate().trim(), t.getPlanFrom(), t.getPlanTo(), t.getAssignee().trim(), t.getReviewer().trim(), t.getDuration());        
        }
        System.out.println();
    }
    
    private String chooseTaskType() {
        System.out.println("Choose Task Type: ");
        System.out.println("1. Code");
        System.out.println("2. Test");
        System.out.println("3. Design");
        System.out.println("4. Review");
        int choice = inputInt("Your choice (1-4)");
        
         switch (choice) {
            case 1:
                return "Code";
            case 2:
                return "Test";
            case 3: 
                return "Design";
            case 4:
                return "Review";
            default:
                return "Unknown";
        }
    }
    
    private String input(String msg) {
        System.out.print(msg + ": ");
        return sc.nextLine().trim();
    }
    
    private int inputInt(String msg) {
        while (true) {
            try {
                return Integer.parseInt(input(msg));
            } catch (Exception e) {
                System.out.println("Invalid. Try again.");
            }
        }
    }
    
    private double inputDouble(String msg) {
        while (true) {
            try {
                return Double.parseDouble(input(msg));
            } catch (Exception e) {
                System.out.println("Invalid number. Try again.");
            }
        }
    }
}
