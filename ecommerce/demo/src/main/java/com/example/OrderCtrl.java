package com.example;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class OrderCtrl {
    private ArrayList<Order> OrdersList = OrderCSV.readOrders();
    private CustomerCtrl cctrl = new CustomerCtrl();
    private ProductCtrl pctrl;
    Scanner scanner = new Scanner(System.in);

    public OrderCtrl(ProductCtrl productCtrl) {
        this.pctrl = productCtrl;
    }

    public void createOrder() {
        LocalDate localDate = LocalDate.now();
        Date date = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

        if (cctrl.isCustomer()) {
            System.out.printf("Insert your ID: ");
            int cid = scanner.nextInt();
            scanner.nextLine();
            boolean foundCustomer = false;

            for (Customer c : cctrl.getCustomersList()) {
                if (c.getCustomerId() == cid) {
                    foundCustomer = true;
                    Order newOrder = new Order(OrdersList.size() + 1, cid, date);
                    boolean addProduct = true;

                    while (addProduct) {
                        System.out.printf("Insert the ID of the product: ");
                        int pid = scanner.nextInt();
                        scanner.nextLine();
                        boolean foundProduct = false;

                        for (Product p : pctrl.getProductsList()) {
                            if (p.getProductID() == pid) {
                                foundProduct = true;
                                System.out.printf("Quantity: ");
                                int qnt = scanner.nextInt();
                                scanner.nextLine();
                                int newStock = p.getStockQuantity() - qnt;

                                if (qnt > p.getStockQuantity()) {
                                    System.out.printf("We dont have %s enouth", p.getProductName());
                                    qnt = qnt + (0 - newStock);
                                    newStock = 0;
                                }

                                Product copy = new Product(p.getProductID(),
                                        p.getProductName(),
                                        p.getCategory(),
                                        p.getPrice(),
                                        p.getStockQuantity(),
                                        p.getDiscount(),
                                        p.getSales(),
                                        p.getDateAdded());

                                if (newStock <= 0) pctrl.getProductsList().remove(p);
                                else p.setStockQuantity(newStock);

                                p.setSales(p.getSales() + 1);

                                newOrder.addItem(copy, qnt);
                                System.out.println("\nProduct added to order");
                                break;
                            }
                        }

                        System.out.printf("Do you want to add more products? (Y/n) ");
                        String follow = scanner.nextLine().toUpperCase();

                        if (!follow.equals("Y")) addProduct = false;

                        if (!foundProduct) System.out.println("Product not found");
                    }
                    OrdersList.add(newOrder);
                    System.out.printf("Order was succesfully created with the ID #%d\n", newOrder.getOrderId());
                    break;
                }
            }

            if (!foundCustomer) System.out.println("Customer not found");

        } else {
            System.out.println("You need to have an account to create an order");
            cctrl.addCustomer();
        }
    }

    public void listOrders() {
        System.out.println("ORDERS LIST");
        for (Order o : OrdersList) {
            System.out.println(o);
        }

        System.out.printf("Do you want to see an order details? (y/N) ");
        String opt = scanner.nextLine().toUpperCase();

        if (opt.equals("Y")) {
            System.out.printf("Insert the ID of the order: ");
            int oid = scanner.nextInt();
            scanner.nextLine();
            boolean found = false;

            for (Order o : OrdersList) {
                if (o.getOrderId() == oid) {
                    found = true;
                    for (OrdedItem i : o.getItems()) {
                        for (Product p : pctrl.getProductsList()) {
                            if (p.getProductID() == i.getProduct().getProductID()) {
                                System.out.println(p);
                                break;
                            }
                        }
                    }
                    break;
                }
            }

            if (!found) System.out.println("Order not found :(");
        }
    }

    public void deleteOrder() {
        System.out.printf("Insert the ID of the order: ");
        int oid = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;

        for (Order o : OrdersList) {
            if (o.getOrderId() == oid) {
                found = true;
                OrdersList.remove(o);
                break;
            }
        }

        if (!found) System.out.println("Order not found :(");
    }

    public void saveOrders() {
        for (Order o : OrdersList) OrderCSV.addOrder(o);
    }
}
