/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author vumin
 */
public class Main {
    public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("TASK MANAGEMENT");
            System.out.println("1. Add Task");
            System.out.println("2. Delete Task");
            System.out.println("3. Show Task");
            System.out.println("4. Exit the program.");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();
            
            switch (choice) {
                case "1":
                    manager.addTask();
                    break;
                case "2":
                    manager.deleteTask();
                    break;
                case "3":
                    manager.showTask();
                    break;
                case "4":
                    return;
            }
        }
    }
}
