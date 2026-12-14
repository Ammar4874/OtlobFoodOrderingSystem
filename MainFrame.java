
package gui;

import javax.swing.*;
import javax.swing.plaf.basic.BasicButtonUI;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {

        Color navy = new Color(23, 36, 58);
        Color orange = new Color(255, 145, 77);
        Color cream = new Color(245, 235, 221);

        setTitle("Otlob - Food Ordering System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(navy);

        JLabel title = new JLabel("OTLOB", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(orange);

        JLabel subtitle = new JLabel(
                "Good food. Fast delivery.",
                JLabel.CENTER
        );
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(cream);

        JPanel headingPanel = new JPanel(new GridLayout(2, 1));
        headingPanel.setBackground(navy);
        headingPanel.add(title);
        headingPanel.add(subtitle);

        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 15, 15));
        buttonPanel.setBackground(navy);
        buttonPanel.setBorder(
                BorderFactory.createEmptyBorder(50, 150, 50, 150)
        );

        JButton customerButton = new JButton("Customer Login");
        JButton adminButton = new JButton("Admin Login");
        JButton exitButton = new JButton("Exit");

        JButton[] buttons = {
                customerButton, adminButton, exitButton
        };

        for (JButton button : buttons) {

            button.setUI(new BasicButtonUI());
            button.setFont(new Font("Arial", Font.BOLD, 17));
            button.setBackground(orange);
            button.setForeground(navy);
            button.setOpaque(true);
            button.setContentAreaFilled(true);
            button.setBorderPainted(false);
            button.setFocusPainted(false);
        }

        customerButton.addActionListener(e -> {
            CustomerLoginFrame frame = new CustomerLoginFrame();
            frame.setVisible(true);
        });

        adminButton.addActionListener(e -> {
            AdminLoginFrame frame = new AdminLoginFrame();
            frame.setVisible(true);
        });

        exitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(customerButton);
        buttonPanel.add(adminButton);
        buttonPanel.add(exitButton);

        mainPanel.add(headingPanel, BorderLayout.NORTH);
        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        add(mainPanel);
    }
}
