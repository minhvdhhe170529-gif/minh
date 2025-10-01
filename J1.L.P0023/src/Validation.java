/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vumin
 */
import java.util.Scanner;

public class Validation {
    private static final Scanner sc = new Scanner(System.in);

    public static String input(String msg) {
        System.out.print(msg + ": ");
        return sc.nextLine().trim();
    }

    public static int inputInt(String msg, int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(input(msg));
                if (val >= min && val <= max) return val;
            } catch (Exception ignored) {}
            System.out.println("Invalid number!");
        }
    }

    public static double inputDouble(String msg, double min, double max) {
        while (true) {
            try {
                double val = Double.parseDouble(input(msg));
                if (val >= min && val <= max) return val;
            } catch (Exception ignored) {}
            System.out.println("Invalid price!");
        }
    }

    public static boolean ask(String msg) {
        System.out.print(msg + " ");
        return sc.nextLine().equalsIgnoreCase("Y");
    }
}

