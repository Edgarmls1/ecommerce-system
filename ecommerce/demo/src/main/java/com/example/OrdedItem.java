package com.example;

public class OrdedItem {
    private Product Product;
    private int Quantity;

    public OrdedItem(Product product, int quantity) {
        this.Product = product;
        this.Quantity = quantity;
    }

    public double calculateSubtotal() {
        return Product.getPrice() * Quantity * (1 - Product.getDiscount());
    }

    public Product getProduct() {
        return Product;
    }

    public int getQuantity() {
        return Quantity;
    } 
}
