package com.example;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

public class CustomerCSV {
    private static String filePath = "/home/edgar/dev/java/ecommerce/demo/src/main/resources/Customers.csv";

    public static void addCustomer(Customer c) {
        try {
            boolean isFile = new File(filePath).exists();

            FileWriter writer = new FileWriter(filePath, StandardCharsets.ISO_8859_1, true);

            if (!isFile) {
                writer.write("CustomerId," +
                        "Email," +
                        "Address," +
                        "Nickname\n"
                );
            }

            writer.write(c.getCustomerId() + "," +
                    c.getEmail() + "," +
                    c.getAddress() + "," +
                    c.getNickname() + "\n"
            );

            writer.flush();

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<Customer> readCustomers() {
        ArrayList<Customer> list = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }

                String[] slices = line.split(",");

                int customerId = Integer.parseInt(slices[0]);
                String email = slices[1];
                String address = slices[2];
                String nickname = slices[3];

                Customer c = new Customer(customerId, email, address, nickname);
                list.add(c);
            }

            reader.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
