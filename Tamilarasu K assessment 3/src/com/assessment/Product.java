package com.assessment;



import java.util.*;

class ProductApp implements Comparable<ProductApp> {

    int id;
    String name;
    String category;
    double price;
    double discount;
    int qty;

   
    ProductApp(int id, String name, String category, double price, double discount, int qty) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.discount = discount;
        this.qty = qty;
    }

    
    public int compareTo(ProductApp p) {
        return this.id - p.id;
    }

    
    public void show() {
        System.out.println(id + " " + name + " " + category + " " + price + " " + discount + " " + qty);
    }
}

public class Product {

    public static void main(String[] args) {

        Scanner scanf = new Scanner(System.in);

        ArrayList<ProductApp> list = new ArrayList<>();

       
        list.add(new ProductApp(3, "iPhone", "Mobile", 80000, 10, 5));
        list.add(new ProductApp(1, "Samsung", "Mobile", 45000, 5, 10));
        list.add(new ProductApp(5, "TV", "Electronics", 30000, 15, 3));
        list.add(new ProductApp(2, "OnePlus", "Mobile", 42000, 8, 7));
        list.add(new ProductApp(4, "Laptop", "Electronics", 60000, 12, 4));

        while (true) {
            System.out.println("\n1. Sort by Id");
            System.out.println("2. Mobiles price > 40000");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int ch = scanf.nextInt();

            switch (ch) {

                case 1:
                    Collections.sort(list);
                    System.out.println("Sorted by Id:");
                    for (ProductApp p : list) {
                        p.show();
                    }
                    break;

                case 2:
                    System.out.println("Mobiles > 40000:");
                    for (ProductApp p : list) {
                        if (p.category.equals("Mobile") && p.price > 40000) {
                            p.show();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Thank   you");
                    return;

                default:
                    System.out.println("Invalid   choice");
            }
            scanf.close();  }
    }
}

