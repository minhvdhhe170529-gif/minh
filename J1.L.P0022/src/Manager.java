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
import java.util.ArrayList;
import java.util.Scanner;

public class Manager {
    private final ArrayList<Candidate> list = new ArrayList<>();
    private final Scanner sc = new Scanner(System.in);

    public void createCandidate(int type) {
        do {
            System.out.println("Creating " + typeName(type) + " Candidate...");
            String id;
            do {
                id = Validation.input("ID");
                if (isDuplicate(id)) System.out.println("ID already exists.");
            } while (isDuplicate(id));

            String fn = Validation.input("First Name");
            String ln = Validation.input("Last Name");
            String birth = String.valueOf(Validation.inputInt("Birth Year", 1900, 2025));
            String addr = Validation.input("Address");
            String phone = Validation.inputPhone();
            String email = Validation.inputEmail();

            Candidate c = null;
            switch (type) {
                case 0:
                    c = new Experience(id, fn, ln, birth, addr, phone, email, type,
                        Validation.inputInt("Years of Experience", 0, 100),
                        Validation.input("Professional Skill"));
                    break;
                case 1:
                    c = new Fresher(id, fn, ln, birth, addr, phone, email, type,
                        Validation.input("Graduation Date"),
                        Validation.inputRank());
                    break;
                case 2:
                    c = new Intern(id, fn, ln, birth, addr, phone, email, type,
                        Validation.input("Majors"),
                        Validation.input("Semester"),
                        Validation.input("University"));
                break;
                default:
                    System.out.println("Invalid candidate type.");
                break;
            }

            if (c != null) list.add(c);
        } while (Validation.askContinue());
    }

    public void searchCandidate() {
        String name = Validation.input("Input Candidate name (First or Last)").toLowerCase();
        int type = Validation.inputInt("Input type of candidate (0-2)", 0, 2);

        System.out.println("The candidates found:");
        int count = 0;
        for (Candidate c : list) {
            if ((c.getFirstName()!= null && c.getFirstName().toLowerCase().contains(name)) ||
                (c.getLastName() != null && c.getLastName().toLowerCase().contains(name))) {
                if (c.getCandidateType() == type) {
                    System.out.println(++count + ". " + c);
                }
            }
        }
        if (count == 0) System.out.println("No matching candidates found.");
    }

    private boolean isDuplicate(String id) {
        return list.stream().anyMatch(c -> c.getId() != null && c.getId().equalsIgnoreCase(id));
    }

    private String typeName(int type) {
        switch (type) {
            case 0:
               return "Experience";
            case 1:
               return "Fresher";
            case 2:
               return "Intern";
            default:
               return "Unknown";
        }
    }
}
