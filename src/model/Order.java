package model;

import java.util.ArrayList;
import java.util.List;

public class Order {
    private final int id;             // Unique order ID
    private final Customer customer;
    private final List<MenuItem> items;

    public Order(int id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
    }

    // Getter for id
    public int getId() {
        return id;
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public double getTotal() {
        double total = 0;
        for (MenuItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public void printBill() {
        System.out.println("\n--- Bill ---");
        System.out.println("Order ID: " + id); 
        System.out.println("Customer: " + customer.getName());
        for (MenuItem item : items) {
            System.out.println(item.getName() + " - ₹" + item.getPrice());
        }
        System.out.println("Total: ₹" + getTotal());
        System.out.println("------------\n");
    }
}
