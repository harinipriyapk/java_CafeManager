package service;

import model.Customer;
import model.MenuItem;
import model.Order;

public class OrderService {

    public Order createOrder(int id, Customer customer) {
        return new Order(id, customer);
    }

    public void addItemToOrder(Order order, MenuItem item) {
        order.addItem(item);
    }

    public void printOrderBill(Order order) {
        order.printBill();
    }
}
