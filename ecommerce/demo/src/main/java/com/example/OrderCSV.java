package com.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class OrderCSV {
    private static String filePath = "/home/edgar/dev/java/ecommerce/demo/src/main/resources/Orders.csv";

    public static void addOrder(Order o) {
        try {
            boolean isFile = new File(filePath).exists();

            FileWriter writer = new FileWriter(filePath, StandardCharsets.ISO_8859_1, true);

            if (!isFile) {
                writer.write("OrderId," +
                        "CustomerId," +
                        "OrderDate\n"
                );
            }
            
            writer.write(o.getOrderId() + "," +
                        o.getCustomerId() + "," +
                        new java.text.SimpleDateFormat("MM/dd/yyyy").format(o.getOrderDate()) + "\n"
            );

            writer.flush();

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Order> readOrders() {
        ArrayList<Order> list = new ArrayList<>();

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

                int orderId = Integer.parseInt(slices[0]);
                int customer = Integer.parseInt(slices[1]);
                Date orderDate = sdf.parse(slices[2]);

                Order o = new Order(orderId, customer, orderDate);
                list.add(o);
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
