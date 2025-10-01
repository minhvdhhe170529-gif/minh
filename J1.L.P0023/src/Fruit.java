/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vumin
 */
public class Fruit {
    private String fruitId;
    private String fruitName;
    private String origin;
    private int quantity;
    private double price;
    
    public Fruit() {
        
    }

    public Fruit(String fruitId, String fruitName, String origin, int quantity, double price) {
        this.fruitId = fruitId;
        this.fruitName = fruitName;
        this.origin = origin;
        this.quantity = quantity;
        this.price = price;
    }

    public String getFruitId() {
        return fruitId;
    }

    public void setFruitId(String fruitId) {
        this.fruitId = fruitId;
    }

    public String getFruitName() {
        return fruitName;
    }

    public void setFruitName(String fruitName) {
        this.fruitName = fruitName;
    }

    public String getOrigin() {
        return origin;
    }

    public void setOrigin(String origin) {
        this.origin = origin;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Origin: %s | Quantity: %d | Price: %.2f$", fruitId, fruitName, origin, quantity, price);
    }
}
