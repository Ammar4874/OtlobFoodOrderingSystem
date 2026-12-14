package models;

import java.util.HashMap;

public class CustomerManager {

    private HashMap<String, Customer> customers;

    public CustomerManager() {
        customers = new HashMap<>();
    }

    public void addCustomer(Customer customer) {
        customers.put(customer.getUsername(), customer);
        System.out.println("Customer added successfully!");
    }

    public Customer findCustomer(String username) {
        return customers.get(username);
    }

    public void displayCustomers() {
        System.out.println("===== REGISTERED CUSTOMERS =====");

        for (String username : customers.keySet()) {
            System.out.println(username);
        }
    }
}