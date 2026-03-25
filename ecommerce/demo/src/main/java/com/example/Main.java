package com.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ProductCtrl productCtrl = new ProductCtrl();
        CustomerCtrl customerCtrl = new CustomerCtrl();
        OrderCtrl orderCtrl = new OrderCtrl(productCtrl);
        productCtrl.setOrderCtrl(orderCtrl);
        
        Scanner scanner = new Scanner(System.in);

        while (true) {
            menu();

            System.out.printf("-> ");
            int opt = scanner.nextInt();
            scanner.nextLine();

            switch (opt) {
                case 1:
                    customerCtrl.addCustomer();
                    break;
                case 2:
                    customerCtrl.modifyCustomer();
                    break;
                case 3:
                    customerCtrl.deleteCustomer();
                    break;
                case 4:
                    productCtrl.addProduct();
                    break;
                case 5:
                    productCtrl.modifyProduct();
                    break;
                case 6:
                    productCtrl.listProducts();
                    break;
                case 7:
                    productCtrl.deleteProduct();
                    break;
                case 8:
                    orderCtrl.createOrder();
                    break;
                case 9:
                    orderCtrl.listOrders();
                    break;
                case 10:
                    orderCtrl.deleteOrder();
                    break;
                case 0:
                    customerCtrl.saveCustomers();
                    productCtrl.saveProducts();
                    orderCtrl.saveOrders();
                    System.out.println("Exiting the Program");
                    System.exit(0);
                default:
                    System.out.println("Invalid option. Try again");
                

            }
        }
    }

    public static void menu() {
        System.out.println("""
            ++====================++====================++
            ||       ..::WELCOME TO THE STORE::..       ||
            ++====================++====================++
            || 1 - Create Account || 2 - Modify Account ||
            || 3 - Delete Account || 4 - Create Product ||
            || 5 - Modify Product || 6 - List Products  ||
            || 7 - Delete Product || 8 - Create Order   ||
            || 9 - List Orders    || 10 - Delete Order  ||
            ||             0 - Save & Close             ||
            ++====================++====================++\n
        """);
    }
}