/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;
import java.util.HashMap;
/**
 *
 * @author vumin
 */

public class FruitManager {
    private final ArrayList<Fruit> fruits = new ArrayList<>();
    private final HashMap<String, ArrayList<Order>> orders = new HashMap<>();

    public void createFruit() {
        do {
            String id = Validation.input("ID");
            String name = Validation.input("Name");
            double price = Validation.inputDouble("Price", 0.01, 1000);
            int quantity = Validation.inputInt("Quantity", 1, 1000);
            String origin = Validation.input("Origin");
            fruits.add(new Fruit(id, name, origin, quantity, price));
        } while (Validation.ask("Do you want to continue (Y/N)?"));
        showFruits();
    }

    public void shopping() {
        ArrayList<Order> cart = new ArrayList<>();
        while (true) {
            showFruits();
            int choice = Validation.inputInt("Select item number", 1, fruits.size());
            if (choice < 1 || choice > fruits.size()) continue;
            Fruit f = fruits.get(choice - 1);
            System.out.println("You selected: " + f.getFruitName());
            int qty = Validation.inputInt("Quantity", 1, f.getQuantity());
            if (qty > f.getQuantity()) {
                System.out.println("Not enough stock.");
                continue;
            }
            cart.add(new Order(f.getFruitId(), f.getFruitName(),qty, f.getPrice()));
            f.setQuantity(f.getQuantity() - qty);
            if (Validation.ask("Do you want to order now (Y/N)?")) break;
        }
        showCart(cart);
        String name = Validation.input("Input your name");
        orders.put(name, cart);
    }

    public void viewOrders() {
        for (String name : orders.keySet()) {
            System.out.println("Customer: " + name);
            ArrayList<Order> items = orders.get(name);
            double total = 0;
            for (int i = 0; i < items.size(); i++) {
                Order o = items.get(i);
                double amount = o.getQuantity() * o.getPrice();
                System.out.printf("%s: %d x %.2f$ = %.2f$\n",
                        o.getFruitName(), o.getQuantity(), o.getPrice(), amount);
                total += amount;
            }
            System.out.println("Total: " + total + "$");
        }
    }

    private void showFruits() {
        System.out.println("List of Fruit:");
        for (int i = 0; i < fruits.size(); i++) {
            Fruit f = fruits.get(i);
            System.out.printf("%d. %s | %s | %.2f$ | Quantity: %d\n",
                i + 1, f.getFruitName(), f.getOrigin(), f.getPrice(), f.getQuantity());
        }
    }

    private void showCart(ArrayList<Order> cart) {
        System.out.println("Your Order:");
        double total = 0;
        for (Order o : cart) {
            System.out.println(o);
            total += o.getAmount();
        }
        System.out.println("Total: " + total + "$");
    }
}

