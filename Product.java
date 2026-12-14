package models;

import exceptions.InvalidPriceException;

public class Product {

    private String name;
    private double price;
    private int quantity;

    public Product(String name, double price, int quantity)
            throws InvalidPriceException {

        this.name = name;
        setPrice(price);
        setQuantity(quantity);
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setPrice(double price)
            throws InvalidPriceException {

        if (price > 0) {
            this.price = price;
        } else {
            throw new InvalidPriceException(
                    "Price must be greater than zero."
            );
        }
    }

    public void setQuantity(int quantity) {
        if (quantity >= 0) {
            this.quantity = quantity;
        }
    }

    public double getTotalPrice() {
        return price * quantity;
    }
}