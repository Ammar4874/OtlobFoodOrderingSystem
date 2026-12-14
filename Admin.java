package models;

import java.util.ArrayList;
import exceptions.InvalidPriceException;

public class Admin extends User {

    public Admin(String name, String username, String password) {
        super(name, username, password);
    }

    public void addProduct(ArrayList<Product> products, Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    public void removeProduct(ArrayList<Product> products, Product product) {
        products.remove(product);
        System.out.println("Product removed successfully!");
    }

    public void updateProductPrice(Product product, double newPrice) {
        try {
            product.setPrice(newPrice);
            System.out.println("Product price updated successfully!");
        } catch (InvalidPriceException e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayProducts(ArrayList<Product> products) {
        System.out.println("----- AVAILABLE PRODUCTS -----");

        for (Product product : products) {
            System.out.println(
                    product.getName() + " - " +
                            product.getPrice() + " EGP"
            );
        }
    }

    public void displayStock(ArrayList<Product> products) {
        System.out.println("----- REMAINING STOCK -----");

        for (Product product : products) {
            System.out.println(
                    product.getName() + ": " +
                            product.getQuantity() + " remaining"
            );
        }
    }

    public void updateOrderStatus(Order order, String newStatus) {
        order.setStatus(newStatus);
        System.out.println(
                "Order " + order.getOrderId() +
                        " status updated to: " + newStatus
        );
    }
}