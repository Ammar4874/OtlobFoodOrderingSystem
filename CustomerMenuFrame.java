
package gui;

import models.Product;
import models.Order;
import models.ProductData;
import interfaces.Payment;
import payments.CashPayment;
import payments.VisaPayment;
import exceptions.OutOfStockException;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;
import java.util.ArrayList;

public class CustomerMenuFrame extends JFrame {

    private ArrayList<Product> products;
    private Order order;

    public CustomerMenuFrame() {

        Color navy = new Color(23, 36, 58);
        Color orange = new Color(255, 145, 77);
        Color cream = new Color(245, 235, 221);

        setTitle("Otlob - Food Menu");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        ProductData.loadProducts();
        products = ProductData.products;
        order = new Order();

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));
        mainPanel.setBackground(navy);
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel title = new JLabel(
                "AVAILABLE FOOD",
                JLabel.CENTER
        );
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(orange);

        JPanel productPanel = new JPanel(
                new GridLayout(products.size(), 1, 10, 10)
        );
        productPanel.setBackground(navy);

        for (Product product : products) {

            JButton productButton = new JButton(
                    product.getName() + "  -  " +
                            product.getPrice() + " EGP"
            );

            productButton.setUI(new BasicButtonUI());
            productButton.setFont(new Font("Arial", Font.BOLD, 16));
            productButton.setBackground(cream);
            productButton.setForeground(navy);
            productButton.setOpaque(true);
            productButton.setContentAreaFilled(true);
            productButton.setBorderPainted(false);
            productButton.setFocusPainted(false);

            productButton.addActionListener(e -> {
                try {
                    order.addProduct(product);

                    JOptionPane.showMessageDialog(
                            this,
                            product.getName() + " added to your order!"
                    );

                } catch (OutOfStockException ex) {
                    JOptionPane.showMessageDialog(this, ex.getMessage());
                }
            });

            productPanel.add(productButton);
        }

        JButton viewOrderButton = new JButton("View My Order");
        JButton confirmButton = new JButton("Confirm and Pay");

        JButton[] actionButtons = {
                viewOrderButton, confirmButton
        };

        for (JButton button : actionButtons) {
            button.setUI(new BasicButtonUI());
            button.setFont(new Font("Arial", Font.BOLD, 14));
            button.setBackground(orange);
            button.setForeground(navy);
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
        }

        viewOrderButton.addActionListener(e -> {
            JOptionPane.showMessageDialog(
                    this,
                    "Order Total: " + order.calculateTotal() + " EGP"
            );
        });

        confirmButton.addActionListener(e -> {

            if (order.calculateTotal() == 30) {
                JOptionPane.showMessageDialog(
                        this,
                        "Please add food before confirming."
                );
                return;
            }

            String[] options = {"Cash", "Visa"};

            int choice = JOptionPane.showOptionDialog(
                    this,
                    "Choose your payment method:",
                    "Payment",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            if (choice == 0) {
                Payment payment = new CashPayment();
                payment.pay(order.calculateTotal());
            } else if (choice == 1) {
                Payment payment = new VisaPayment();
                payment.pay(order.calculateTotal());
            } else {
                return;
            }

            order.confirmOrder();

            JOptionPane.showMessageDialog(
                    this,
                    "Order confirmed!\nTotal: " +
                            order.calculateTotal() + " EGP"
            );

            dispose();
        });

        JPanel bottomPanel = new JPanel(new GridLayout(1, 2, 15, 10));
        bottomPanel.setBackground(navy);
        bottomPanel.add(viewOrderButton);
        bottomPanel.add(confirmButton);

        mainPanel.add(title, BorderLayout.NORTH);
        mainPanel.add(productPanel, BorderLayout.CENTER);
        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }
}
