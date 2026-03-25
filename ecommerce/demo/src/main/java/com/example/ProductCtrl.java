package com.example;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

public class ProductCtrl {
    private ArrayList<Product> ProductsList = ProductCSV.readProducts();
    private OrderCtrl orderCtrl;
    Scanner scanner = new Scanner(System.in);

    public ProductCtrl() { }
    
    public void addProduct() {
        int id = ProductsList.size() + 1;
        int stock = 1;
        int sales = 0;
        LocalDate localDate = LocalDate.now();
        Date date = Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

        System.out.printf("Product name: ");
        String name = scanner.nextLine();
        System.out.printf("Product category: ");
        String category = scanner.nextLine();
        System.out.printf("Product price (10.0): ");
        double price = scanner.nextDouble();
        scanner.nextLine();
        System.out.printf("Set discount (0 - 100): ");
        int discountPercent = scanner.nextInt();
        scanner.nextLine();
        double discount = discountPercent/100.0;

        Product p = new Product(id, name, category, price, stock, discount, sales, date);
        ProductsList.add(p);

        System.out.printf("Product %s has succesful added to the database\n", name);
    }

    public void modifyProduct() {
        System.out.printf("Insert the ID of the product: ");
        int pid = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;

        for (Product p : ProductsList) {
            if (p.getProductID() == pid) {
                found = true;
                System.out.println("What do you want to modify:\n 1 - Name\n 2 - Category\n 3 - Price\n 4 - Stock");
                int opt = scanner.nextInt();
                scanner.nextLine();

                switch (opt) {
                    case 1:
                        System.out.printf("Insert the new name: ");
                        String newName = scanner.nextLine();
                        p.setProductName(newName);
                        break;
                    case 2:
                        System.out.printf("Insert the new category: ");
                        String newCategory = scanner.nextLine();
                        p.setCategory(newCategory);
                        break;
                    case 3:
                        System.out.printf("Insert the new price (10.0): ");
                        double newPrice = scanner.nextDouble();
                        p.setPrice(newPrice);
                        break;
                    case 4:
                        System.out.printf("Insert the new stock (added): ");
                        int newStock = scanner.nextInt();
                        p.setStockQuantity(p.getStockQuantity() + newStock);
                        break;
                }
                break;
            }
        }

        if (!found) System.out.println("Product not found :(");
    }

    public void listProducts() {
        String categories = "Electronics,Clothing,Home & Kitchen,Books,Toys & Games,Vitamins and supplements,Skin care,Makeup,Coats and jackets,Bicycles,Art and crafting materials,Drinkware,Perfume and cologne,Wine,Socks,Bedsheets,Posters and artwork,Candles,Bath and body,Cookware,Nail care,Underwear,Motor vehicle parts,Mobile phone accessories,Blankets";
        String[] availableCategories = categories.split(",");

        System.out.println("""
            AVAILABLE CATEGORIES

            1 - Electronics    2- Clothing    3 - Home & Kitchen    4 - Books    5 - Toys & Games
            6 - Vitamins and supplements    7 - Skin care    8 - Makeup    9 - Coats and jackets    10 - Bicycles
            11 - Art and crafting materials    12 - Drinkware    13 - Perfume and cologne    14 - Wine    15 - Socks
            16 - Bedsheets    17 - Posters and artwork    18 - Candles    19 - Bath and body    20 - Cookware
            21 - Nail care    22 - Underwear    23 - Motor vehicle parts    24 - Mobile phone accessories    25 - Blankets

            SELECT A CATEGORY TO FILTER:
        """);
        int opt = scanner.nextInt();
        scanner.nextLine();

        int pageSize = 10;
        int currentPage = 0;
        ArrayList<Product> filtered = new ArrayList<>();

        for (Product p : ProductsList) {
            if (p.getCategory().equals(availableCategories[opt - 1])) {
                filtered.add(p);
            }
        }

        int totalPages = Math.max(1, (int) Math.ceil((double) filtered.size() / pageSize));

        while (true) {
            int start = currentPage * pageSize;
            int end = Math.max(start + pageSize, filtered.size());

            System.out.printf("\n--- Category: %s | Page: %d / %d ---\n", availableCategories[opt - 1], currentPage + 1, totalPages);

            for (int i = start; i < end; i++) {
                System.out.println(filtered.get(i));
            }

            System.out.println("\nN - Next | P - Previous | Q - Quit");
            String input = scanner.nextLine().toUpperCase();

            switch (input) {
                case "N":
                    if (currentPage < totalPages - 1) currentPage++;
                    else System.out.println("Already on the last page");
                    break;
                case "P":
                    if (currentPage > 0) currentPage--;
                    else System.out.println("Already on the first page");
                    break;
                case "Q":
                    System.out.printf("\nDo you want to create an order? (y/N) ");
                    String order = scanner.nextLine().toUpperCase();

                    if (order.equals("Y")) orderCtrl.createOrder();
                    return;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
    }

    public void deleteProduct() {
        System.out.printf("Insert the ID of the product: ");
        int pid = scanner.nextInt();
        scanner.nextLine();
        boolean found = false;

        for (Product p : ProductsList) {
            if (p.getProductID() == pid) {
                found = true;
                ProductsList.remove(p);
                break;
            }
        }

        if (!found) System.out.println("Product not found :(");
    }

    public void saveProducts() {
        for (Product p : ProductsList) ProductCSV.addProduct(p);
    }

    public ArrayList<Product> getProductsList() {
        return ProductsList;
    }

    public void setOrderCtrl(OrderCtrl orderCtrl) {
        this.orderCtrl = orderCtrl;
    }
}
