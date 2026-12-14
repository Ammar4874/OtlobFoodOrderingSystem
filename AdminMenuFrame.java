package gui;

import models.Product;
import models.Admin;
import models.ProductData;
import exceptions.InvalidPriceException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

public class AdminMenuFrame extends JFrame {

    private ArrayList<Product> products;
    private Admin admin;

    public AdminMenuFrame() {

        setTitle("Otlob - Admin Dashboard");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        ProductData.loadProducts();
        products = ProductData.products;
        admin = new Admin("Administrator", "admin", "123");

        JPanel mainPanel = new JPanel(new BorderLayout());
        JLabel title = new JLabel("Admin Dashboard", JLabel.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(6, 1, 10, 10));

        JButton viewButton = new JButton("View Products");
        JButton addButton = new JButton("Add Product");
        JButton removeButton = new JButton("Remove Product");
        JButton updateButton = new JButton("Update Product Price");
        JButton stockButton = new JButton("View Stock");
        JButton exitButton = new JButton("Exit");

        viewButton.addActionListener(e -> {
            String message = "";

            for (Product product : products) {
                message += product.getName() + " - "
                        + product.getPrice() + " EGP\n";
            }

            JOptionPane.showMessageDialog(this, message);
        });

        addButton.addActionListener(e -> {

            JTextField nameField = new JTextField();
            JTextField priceField = new JTextField();
            JTextField quantityField = new JTextField();

            JPanel inputPanel = new JPanel(new GridLayout(3, 2));

            inputPanel.add(new JLabel("Product Name:"));
            inputPanel.add(nameField);
            inputPanel.add(new JLabel("Price:"));
            inputPanel.add(priceField);
            inputPanel.add(new JLabel("Quantity:"));
            inputPanel.add(quantityField);

            int result = JOptionPane.showConfirmDialog(
                    this, inputPanel, "Add Product",
                    JOptionPane.OK_CANCEL_OPTION
            );

            if (result == JOptionPane.OK_OPTION) {
                try {
                    Product product = new Product(
                            nameField.getText(),
                            Double.parseDouble(priceField.getText()),
                            Integer.parseInt(quantityField.getText())
                    );

                    admin.addProduct(products, product);
                    JOptionPane.showMessageDialog(this, "Product added successfully!");

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this, "Enter valid numbers.");
                } catch (InvalidPriceException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            }
        });

        removeButton.addActionListener(e -> {

            String productName = JOptionPane.showInputDialog(
                    this, "Enter the product name to remove:"
            );

            if (productName != null) {
                Product selectedProduct = null;

                for (Product product : products) {
                    if (product.getName().equalsIgnoreCase(productName)) {
                        selectedProduct = product;
                        break;
                    }
                }

                if (selectedProduct != null) {
                    admin.removeProduct(products, selectedProduct);
                    JOptionPane.showMessageDialog(this, "Product removed successfully!");
                } else {
                    JOptionPane.showMessageDialog(this, "Product not found.");
                }
            }
        });

        updateButton.addActionListener(e -> {

            String productName = JOptionPane.showInputDialog(
                    this, "Enter the product name:"
            );

            if (productName != null) {
                Product selectedProduct = null;

                for (Product product : products) {
                    if (product.getName().equalsIgnoreCase(productName)) {
                        selectedProduct = product;
                        break;
                    }
                }

                if (selectedProduct == null) {
                    JOptionPane.showMessageDialog(this, "Product not found.");
                    return;
                }

                String newPriceText = JOptionPane.showInputDialog(
                        this, "Enter the new price:"
                );

                if (newPriceText != null) {
                    try {
                        double newPrice = Double.parseDouble(newPriceText);
                        admin.updateProductPrice(selectedProduct, newPrice);

                        JOptionPane.showMessageDialog(
                                this, "Price update request completed."
                        );

                    } catch (NumberFormatException ex) {
                        JOptionPane.showMessageDialog(this, "Enter a valid price.");
                    }
                }
            }
        });

        stockButton.addActionListener(e -> {
            String message = "";

            for (Product product : products) {
                message += product.getName() + ": "
                        + product.getQuantity() + " remaining\n";
            }

            JOptionPane.showMessageDialog(this, message);
        });

        exitButton.addActionListener(e -> dispose());

        buttonPanel.add(viewButton);
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(updateButton);
        buttonPanel.add(stockButton);
        buttonPanel.add(exitButton);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        add(mainPanel);
    }
}