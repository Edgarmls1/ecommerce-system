package com.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.ArrayList;


public class ProductCSV {
    private static String filePath = "/home/edgar/dev/java/ecommerce/demo/src/main/resources/Products.csv";

    public static void addProduct(Product p) {
        try {
            boolean isFile = new File(filePath).exists();

            FileWriter writer = new FileWriter(filePath, StandardCharsets.ISO_8859_1, true);

            if (!isFile) {
                writer.write("ProductID," +
                        "ProductName," +
                        "Category," +
                        "Price," +
                        "StockQuantity," +
                        "Discount," +
                        "Sales," +
                        "DateAdded\n"
                );
            }

            writer.write(p.getProductID() + "," +
                    p.getProductName() + "," +
                    p.getCategory() + "," +
                    p.getPrice() + "," +
                    p.getStockQuantity() + "," +
                    p.getDiscount() + "," +
                    p.getSales() + "," +
                    new java.text.SimpleDateFormat("MM/dd/yyyy").format(p.getDateAdded()) + "\n"
            );

            writer.flush();

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static ArrayList<Product> readProducts() {
        ArrayList<Product> list = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;
            boolean firstLine = true;
            SimpleDateFormat sdf = new java.text.SimpleDateFormat("MM/dd/yyyy");

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] slices = line.split(",");

                int productID = Integer.parseInt(slices[0]);
                String productName = slices[1];
                String category = slices[2];
                double price = Double.parseDouble(slices[3]);
                int stockQuantity = Integer.parseInt(slices[4]);
                double discount = Double.parseDouble(slices[5]);
                int sales = Integer.parseInt(slices[6]);
                Date dateAdded = sdf.parse(slices[7]);

                Product p = new Product(productID, productName, category, price, stockQuantity, discount, sales, dateAdded);
                list.add(p);
            }
            
            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
