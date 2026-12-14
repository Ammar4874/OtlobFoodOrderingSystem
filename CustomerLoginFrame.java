
package gui;

import models.Customer;

import javax.swing.*;
import java.awt.*;

public class CustomerLoginFrame extends JFrame {

    public CustomerLoginFrame() {

        Color navy = new Color(23, 36, 58);
        Color orange = new Color(255, 145, 77);
        Color cream = new Color(245, 235, 221);

        setTitle("Customer Login");
        setSize(420, 280);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(3, 2, 12, 15));
        panel.setBackground(cream);
        panel.setBorder(
                BorderFactory.createEmptyBorder(35, 30, 35, 30)
        );

        JLabel usernameLabel = new JLabel("Username:");
        JLabel passwordLabel = new JLabel("Password:");

        usernameLabel.setForeground(navy);
        passwordLabel.setForeground(navy);

        usernameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 15));

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        JButton loginButton = new JButton("Login");
        loginButton.setBackground(orange);
        loginButton.setForeground(navy);
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setFocusPainted(false);

        Customer customer = new Customer("Ahmed", "ahmed", "123");

        loginButton.addActionListener(e -> {

            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            if (customer.login(username, password)) {

                JOptionPane.showMessageDialog(
                        this, "Welcome, " + customer.getName() + "!"
                );

                CustomerMenuFrame menuFrame = new CustomerMenuFrame();
                menuFrame.setVisible(true);

                dispose();

            } else {
                JOptionPane.showMessageDialog(
                        this, "Incorrect username or password."
                );
            }
        });

        panel.add(usernameLabel);
        panel.add(usernameField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(new JLabel(""));
        panel.add(loginButton);

        add(panel);
    }
}
