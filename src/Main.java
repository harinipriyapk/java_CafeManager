import java.util.Scanner;
import model.Customer;
import model.MenuItem;
import model.Order;
import service.OrderService;

public class Main {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {  // ✅ fixed
            OrderService orderService = new OrderService();

            System.out.print("Enter Customer Name: ");
            String customerName = sc.nextLine();
            Customer customer = new Customer(customerName);

            // Create Order
            Order order = orderService.createOrder(1, customer);

            // Add items
            orderService.addItemToOrder(order, new MenuItem("Coffee", 50));
            orderService.addItemToOrder(order, new MenuItem("Sandwich", 120));
            orderService.addItemToOrder(order, new MenuItem("Cake", 90));

            // Print Bill
            orderService.printOrderBill(order);
        }
    }
}
