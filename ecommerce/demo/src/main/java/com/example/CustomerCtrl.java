package com.example;

import java.util.ArrayList;
import java.util.Scanner;

public class CustomerCtrl {
    private ArrayList<Customer> CustomersList = CustomerCSV.readCustomers();
    Scanner scanner = new Scanner(System.in);

    public CustomerCtrl() { }
    
    public void addCustomer() {
        int id = CustomersList.size() + 1;

        System.out.printf("Insert your nickname: ");
        String name = scanner.nextLine();
        System.out.printf("Insert your email: ");
        String email = scanner.nextLine();
        System.out.printf("Insert your address: ");
        String address = scanner.nextLine();

        for (Customer c : CustomersList) {
            if (c.getEmail().equals(email)) {
                System.out.printf("This email is already atached to an account\nYour ID is #%d\n", c.getCustomerId());
                break;
            }
        }

        Customer customer = new Customer(id, email, address, name);
        CustomersList.add(customer);
        System.out.printf("Customer %s has succesful added to the database\nYour ID is #%d\n", name, id);
    }

    public void modifyCustomer() {
        System.out.printf("Insert the ID of the customer: ");
        int cid = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;

        for (Customer c : CustomersList) {
            if (c.getCustomerId() == cid) {
                found = true;
                System.out.println("What do you want to modify:\n 1 - Nickname\n 2 - Email\n 3 - Address");
                int opt = scanner.nextInt();
                scanner.nextLine();

                switch (opt) {
                    case 1:
                        System.out.printf("Insert the new nickname: ");
                        String newName = scanner.nextLine();
                        c.setNickname(newName);
                        break;
                    case 2:
                        System.out.printf("Insert the new email: ");
                        String newEmail = scanner.nextLine();
                        c.setEmail(newEmail);
                        break;
                    case 3:
                        System.out.printf("Insert the new address: ");
                        String newAddress = scanner.nextLine();
                        c.setAddress(newAddress);
                        break;
                }
                break;
            }
        }

        if (!found) System.out.println("Customer not found :(");
    }

    public boolean isCustomer() {
        System.out.printf("Do you have an account? (y/N) ");
        String hasAccount = scanner.nextLine().toUpperCase();
        boolean isAccount = false;

        if (hasAccount.equals("Y")) {
            System.out.printf("Insert your email: ");
            String email = scanner.nextLine();
            boolean found = false;

            for (Customer c : CustomersList) {
                if (c.getEmail().equals(email)) {
                    found = true;
                    isAccount = true;
                    System.out.printf("Your account was founded with the ID #%d\nDo you want to modify it? (y/N)\n", c.getCustomerId());
                    String mod = scanner.nextLine().toUpperCase();

                    if (mod.equals("Y")) modifyCustomer();
                    else break;
                }
            }
            
            if (!found) System.out.println("Account not found :(");

            if (!isAccount) {
                System.out.printf("Do you want to create one? (y/N) ");
                String create = scanner.nextLine().toUpperCase();
            
                if (create.equals("Y")) addCustomer();
                isAccount = true;
                return isAccount;
            }            
        } else {
            System.out.printf("Do you want to create one? (y/N) ");
            String create = scanner.nextLine().toUpperCase();

            if (create.equals("Y")) addCustomer();
            isAccount = true;
            return isAccount;
        }

        return isAccount;
    }

    public void deleteCustomer() {
        System.out.printf("Insert the ID of the customer: ");
        int cid = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;

        for (Customer c : CustomersList) {
            if (c.getCustomerId() == cid) {
                found = true;
                CustomersList.remove(c);
                break;
            }
        }

        if (!found) System.out.println("Customer not found :(");
    }

    public void saveCustomers() {
        for (Customer c : CustomersList) CustomerCSV.addCustomer(c);
    }

    public ArrayList<Customer> getCustomersList() {
        return CustomersList;
    }
}
