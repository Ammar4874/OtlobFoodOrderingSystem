package models;

import java.util.ArrayList;
import exceptions.OutOfStockException;

public class Order {

    private static int nextOrderId = 1;

    private int orderId;
    private ArrayList<Product> products;
    private double deliveryFee;
    private String status;

    public Order() {
        orderId = nextOrderId;
        nextOrderId++;

        products = new ArrayList<>();
        deliveryFee = 30;
        status = "Pending";
    }

    public int getOrderId() {
        return orderId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void addProduct(Product product) throws OutOfStockException {

        if (product.getQuantity() > 0) {
            products.add(product);
            product.setQuantity(product.getQuantity() - 1);

            System.out.println(product.getName() + " added to order!");
        } else {
            throw new OutOfStockException(
                    product.getName() + " is out of stock!"
            );
        }
    }

    public double calculateTotal() {
        double total = 0;

        for (Product product : products) {
            total += product.getPrice();
        }

        return total + deliveryFee;
    }

    public void displayOrder() {
        System.out.println("----- ORDER DETAILS -----");
        System.out.println("Order ID: " + orderId);

        for (Product product : products) {
            System.out.println(
                    product.getName() + " - " +
                            product.getPrice() + " EGP"
            );
        }

        System.out.println("Delivery Fee: " + deliveryFee + " EGP");
        System.out.println("Status: " + status);
        System.out.println("-------------------------");
        System.out.println("Total: " + calculateTotal() + " EGP");
    }

    public void confirmOrder() {
        status = "Confirmed";
        System.out.println("Your order has been confirmed!");
    }
}