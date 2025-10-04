package service;

import java.util.ArrayList;
import java.util.List;

public class MenuService {
    private final List<Menu> menuItems;

    public MenuService() {
        menuItems = new ArrayList<>();
        menuItems.add(new Menu(1, "Coffee", 50));
        menuItems.add(new Menu(2, "Tea", 30));
        menuItems.add(new Menu(3, "Sandwich", 80));
        menuItems.add(new Menu(4, "Pastry", 60));
    }

    public void displayMenu() {
        System.out.println("\n--- Cafe Menu ---");
        for (Menu item : menuItems) {
            System.out.println(item);
        }
        System.out.println("----------------\n");
    }

    public Menu getItemById(int id) {
        for (Menu item : menuItems) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }
}
