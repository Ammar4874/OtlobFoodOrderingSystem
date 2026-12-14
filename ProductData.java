package models;

import java.util.ArrayList;
import exceptions.InvalidPriceException;

public class ProductData {

    public static ArrayList<Product> products = new ArrayList<>();

    public static void loadProducts() {

        if (products.isEmpty()) {
            try {
                products.add(new Product("Burger", 150, 10));
                products.add(new Product("Pizza", 200, 8));
                products.add(new Product("Chicken Sandwich", 100, 12));
                products.add(new Product("Pasta", 130, 7));
            } catch (InvalidPriceException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}