package models;

import java.util.ArrayList;

public class Customer extends User {

    private ArrayList<Order> orderHistory;

    public Customer(String name, String username, String password) {
        super(name, username, password);
        orderHistory = new ArrayList<>();
    }

    public void placeOrder(Order order) {
        orderHistory.add(order);
        System.out.println("Order placed successfully!");
    }

    public void displayOrderHistory() {
        System.out.println("===== ORDER HISTORY =====");

        if (orderHistory.isEmpty()) {
            System.out.println("No previous orders.");
        } else {
            for (Order order : orderHistory) {
                System.out.println(
                        "Order ID: " + order.getOrderId()
                                + " | Total: " + order.calculateTotal() + " EGP"
                );
            }
        }
    }
}