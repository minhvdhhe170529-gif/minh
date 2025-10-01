/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vumin
 */
import java.util.Scanner;
import java.util.regex.Pattern;

public class Validation {
    private static final Scanner sc = new Scanner(System.in);

    public static String input(String field) {
        System.out.print(field + ": ");
        return sc.nextLine().trim();
    }

    public static boolean askContinue() {
        System.out.print("Do you want to continue (Y/N)? ");
        return sc.nextLine().equalsIgnoreCase("Y");
    }

    public static int inputInt(String field, int min, int max) {
        while (true) {
            try {
                int val = Integer.parseInt(input(field));
                if (val >= min && val <= max) return val;
            } catch (Exception ignored) {}
            System.out.println("Invalid number!");
        }
    }

    public static String inputPhone() {
        while (true) {
            String phone = input("Phone");
            if (phone.matches("\\d{10,}")) return phone;
            System.out.println("Invalid phone!");
        }
    }

    public static String inputEmail() {
        while (true) {
            String email = input("Email");
            if (Pattern.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$", email)) return email;
            System.out.println("Invalid email!");
        }
    }

    public static String inputRank() {
        String[] ranks = {"Excellence", "Good", "Fair", "Poor"};
        while (true) {
            String rank = input("Graduation Rank");
            for (String r : ranks) {
                if (r.equalsIgnoreCase(rank)) return r;
            }
            System.out.println("Choose from: Excellence, Good, Fair, Poor.");
        }
    }
}
