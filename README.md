# Ecommerce System

Project made with the intention to create a **system to an ecommerce** (or an normal store), in the program you can create, list, update and delete, customers, products and ordres. When you close the program it **automaticaly saves** all the changes in a **csv** file. The two datasets that come with the program were catched from the website [Kaggle](https://www.kaggle.com/).

## Code Explanation

### Product

| **ATRIBUT** | **TYPE** | **DOES** | **EXAMPLE** |
| :--- | :---: | :---: | ---: |
| **ProductID** | ***int*** | auto incremented unique id | - |
| **ProductName** | ***String*** | user input name | Headphones |
| **Category** | ***String*** | user input category | Electronics |
| **Price** | ***double*** | user input price | 400.31 |
| **StockQuantity** | ***int*** | auto increment stock | 20 |
| **Discount** | ***double*** | user input discount | 0.08 |
| **Sales** | ***int*** | auto increment and decrement | 466 |
| **DateAdded** | ***Date*** | auto generated based in local date | 9/28/2023 |


- [Product](ecommerce/demo/src/main/java/com/example/Product.java)
    - Classs used to instance product object.


- [ProductCSV](ecommerce/demo/src/main/java/com/example/ProductCSV.java)
    - Class used to read and write products from/in csv file.


- [ProductCtrl](ecommerce/demo/src/main/java/com/example/ProductCtrl.java)
    - Class used to create, list, update and delete products.


### Customer

| **ATRIBUT** | **TYPE** | **DOES** | **EXAMPLE** |
| :--- | :---: | :---: | ---: |
| **CustomerId** | ***int*** | auto incremented unique id | - |
| **Email** | ***String*** | user input email | mstephenson@fernandez.com |
| **Address** | ***String*** | user input address | "835 Frank Tunnel Wrightmouth, MI 82180-9605" |
| **Nickname** | ***String*** | user choses their nickname | Violet |


- [Customer](ecommerce/demo/src/main/java/com/example/Customer.java)
    - Classs used to instance customer object.


- [CustomerCSV](ecommerce/demo/src/main/java/com/example/CustomerCSV.java)
    - Class used to read and write customers from/in csv file.


- [CustomerCtrl](ecommerce/demo/src/main/java/com/example/CustomerCtrl.java)
    - Class used to create, update and delete customers.


### Order

| **ATRIBUT** | **TYPE** | **DOES** | **EXAMPLE** |
| :--- | :---: | :---: | ---: |
| **OrderId** | ***int*** | auto increment id | - |
| **CustomerId** | ***int*** | auto imported from class Customer | - |
| **Items** | ***ArrayList of OrdedItem*** | - | - |


- [Order](ecommerce/demo/src/main/java/com/example/Order.java)
    - Classs used to instance order object.


- [OrderCSV](ecommerce/demo/src/main/java/com/example/OrderCSV.java)
    - Class used to read and write orders from/in csv file.


- [OrderCtrl](ecommerce/demo/src/main/java/com/example/OrderCtrl.java)
    - Class used to create, list and delete orders.


- [OrdedItem](ecommerce/demo/src/main/java/com/example/OrderdItem.java)
    - A auxiliar class used to create item per item in orders list.