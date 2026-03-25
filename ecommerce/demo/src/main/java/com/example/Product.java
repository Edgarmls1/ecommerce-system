package com.example;

import java.util.Date;

public class Product {
    private int ProductID;
    private String ProductName;
    private String Category;
    private double Price;
    private int StockQuantity;
    private double Discount;
    private int Sales;
    private Date DateAdded;
    
    public Product(int productID, String productName, String category, double price, int stockQuantity, double discount, int sales, Date dateAdded) {
        this.ProductID = productID;
        this.ProductName = productName;
        this.Category = category;
        this.Price = price;
        this.StockQuantity = stockQuantity;
        this.Discount = discount;
        this.Sales = sales;
        this.DateAdded = dateAdded;
    }

    public String toString() {
        return "#" + ProductID + " - " + ProductName + " - $" + Price * (1 - Discount);
    }

    public int getProductID() {
        return ProductID;
    }

    public String getProductName() {
        return ProductName;
    }

    public String getCategory() {
        return Category;
    }

    public double getPrice() {
        return Price;
    }

    public int getStockQuantity() {
        return StockQuantity;
    }

    public double getDiscount() {
        return Discount;
    }

    public int getSales() {
        return Sales;
    }

    public Date getDateAdded() {
        return DateAdded;
    }

    public void setProductName(String productName) {
        this.ProductName = productName;
    }

    public void setCategory(String category) {
        this.Category = category;
    }

    public void setPrice(double price) {
        this.Price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        this.StockQuantity = stockQuantity;
    }

    public void setDiscount(double discount) {
        this.Discount = discount;
    }

    public void setSales(int sales) {
        this.Sales = sales;
    }
}
