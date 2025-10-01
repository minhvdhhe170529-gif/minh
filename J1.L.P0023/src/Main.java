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
        FruitManager manager = new FruitManager();
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("1. Create Fruit");
            System.out.println("2. View orders");
            System.out.println("3. Shopping");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            String choice = sc.nextLine();
            
            switch (choice) {
                case "1":
                    manager.createFruit();
                    break;
                case "2":
                    manager.viewOrders();
                    break;
                case "3":
                    manager.shopping();
                    break;
                case "4":
                    return;
            }
        }
    }
}
