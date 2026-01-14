package org.example;

import org.example.model.Customer;
import org.example.model.Order;
import org.example.model.Product;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Java Streams & Lambda - Catalogo Prodotti ===\n");

        // Creazione dati di test
        List<Product> products = Arrays.asList(
                new Product(1L, "Java Book", "Books", 150.0),
                new Product(2L, "Python Book", "Books", 80.0),
                new Product(3L, "Baby Bottle", "Baby", 25.0),
                new Product(4L, "Boys Shirt", "Boys", 45.0),
                new Product(5L, "Girls Dress", "Girls", 55.0)
        );

        List<Customer> customers = Arrays.asList(
                new Customer(1L, "Alice", 1),
                new Customer(2L, "Bob", 2),
                new Customer(3L, "Charlie", 2)
        );

        List<Order> orders = Arrays.asList(
                new Order(1L, "Delivered", LocalDate.of(2021, 2, 15), LocalDate.of(2021, 2, 20),
                        Arrays.asList(products.get(0), products.get(2)), customers.get(1)),
                new Order(2L, "Pending", LocalDate.of(2021, 3, 10), LocalDate.of(2021, 3, 15),
                        Arrays.asList(products.get(3)), customers.get(2)),
                new Order(3L, "Delivered", LocalDate.of(2021, 1, 5), LocalDate.of(2021, 1, 10),
                        Arrays.asList(products.get(1)), customers.get(0))
        );

        // Esercizio 1
        System.out.println("--- Esercizio #1: Libri > 100€ ---");
        List<Product> result1 = Exercises.exercise1(products);
        if (result1 != null) result1.forEach(System.out::println);

        // Esercizio 2
        System.out.println("\n--- Esercizio #2: Ordini con prodotti Baby ---");
        List<Order> result2 = Exercises.exercise2(orders);
        if (result2 != null) result2.forEach(System.out::println);

        // Esercizio 3
        System.out.println("\n--- Esercizio #3: Prodotti Boys con sconto 10% ---");
        List<Product> result3 = Exercises.exercise3(products);
        if (result3 != null) result3.forEach(System.out::println);

        // Esercizio 4
        System.out.println("\n--- Esercizio #4: Prodotti di clienti Tier 2 (Feb-Apr 2021) ---");
        List<Product> result4 = Exercises.exercise4(orders);
        if (result4 != null) result4.forEach(System.out::println);
    }
}