package models;

import java.util.ArrayList;

public class Restaurant {

    private String name;
    private ArrayList<Product> products;

    public Restaurant(String name) {
        this.name = name;
        products = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public void displayMenu() {
        System.out.println("===== " + name + " MENU =====");

        for (Product product : products) {
            System.out.println(
                    product.getName() + " - " +
                            product.getPrice() + " EGP"
            );
        }
    }
}