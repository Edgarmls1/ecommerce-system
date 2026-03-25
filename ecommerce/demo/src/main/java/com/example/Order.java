package com.example;

import java.util.ArrayList;
import java.util.Date;

public class Order {
    private int OrderId;
    private int CustomerId;
    private ArrayList<OrdedItem> Items = new ArrayList<>();
    private Date OrderDate;

    public Order(int orderId, int customerId, Date orderDate) {
        this.OrderId = orderId;
        this.CustomerId = customerId;
        this.OrderDate = orderDate;

    }

    public void addItem(Product p, int quantity) {
        OrdedItem item = new OrdedItem(p, quantity);
        Items.add(item);
    }

    public double calculateTotal() {
        double total = 0;
        for (OrdedItem i : Items) {
            total += i.calculateSubtotal();
        }
        return total;
    }

    public String toString() {
        return "#" + OrderId + " - " + (Items.size() + 1) + " items - $" + calculateTotal() + " | " + OrderDate;
    }

    public int getOrderId() {
        return OrderId;
    }

    public int getCustomerId() {
        return CustomerId;
    }

    public ArrayList<OrdedItem> getItems() {
        return Items;
    }

    public Date getOrderDate() {
        return OrderDate;
    }
}
