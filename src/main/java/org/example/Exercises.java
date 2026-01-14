package org.example;

import org.example.model.Customer;
import org.example.model.Order;
import org.example.model.Product;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.stream.Stream;

public class Exercises {

    /**
     * Esercizio #1
     * Ottenere una lista di prodotti che:
     * - appartengono alla categoria "Books"
     * - hanno un prezzo maggiore di 100
     */
    public static List<Product> exercise1(List<Product> products) {
        if (products == null) {
            return List.of();
        }

        return products.stream()
                .filter(Objects::nonNull)
                .filter(p -> "Books".equals(p.getCategory()))
                .filter(p -> p.getPrice() != null && p.getPrice() > 100)
                .toList();
    }



    /**
     * Esercizio #2
     * Ottenere una lista di ordini che contengono prodotti
     * appartenenti alla categoria "Baby"
     */
    public static List<Order> exercise2(List<Order> orders) {
        if (orders == null) return List.of();

        return orders.stream()
                .filter(Objects::nonNull)
                .filter(order -> order.getProducts() != null)
                .filter(order -> order.getProducts().stream()
                        .filter(Objects::nonNull)
                        .anyMatch(p -> "Baby".equals(p.getCategory())))
                .toList();
    }



    /**
     * Esercizio #3
     * Ottenere una lista di prodotti che:
     * - appartengono alla categoria "Boys"
     * - applicare uno sconto del 10% al loro prezzo
     */
    public static List<Product> exercise3(List<Product> products) {
        if (products == null) return List.of();

        return products.stream()
                .filter(Objects::nonNull)
                .filter(p -> "Boys".equals(p.getCategory()))
                .filter(p -> p.getPrice() != null)
                .map(p -> new Product(
                        p.getId(),
                        p.getName(),
                        p.getCategory(),
                        p.getPrice() * 0.9
                ))
                .toList();
    }


    /**
     * Esercizio #4
     * Ottenere una lista di prodotti:
     * - ordinati da clienti di livello (tier) pari a 2
     * - con data dell'ordine compresa tra 01-Feb-2021 e 01-Apr-2021
     */
    public static List<Product> exercise4(List<Order> orders) {
        if (orders == null) return List.of();

        LocalDate start = LocalDate.of(2021, 2, 1);
        LocalDate end = LocalDate.of(2021, 4, 1);

        return orders.stream()
                .filter(Objects::nonNull)
                .filter(order -> {
                    Customer c = order.getCustomer();
                    return c != null && Integer.valueOf(2).equals(c.getTier());
                })
                .filter(order -> {
                    LocalDate d = order.getOrderDate();
                    return d != null && !d.isBefore(start) && !d.isAfter(end); // inclusivo
                })
                .flatMap(order -> {
                    List<Product> ps = order.getProducts();
                    return ps == null ? Stream.empty() : ps.stream();
                })
                .filter(Objects::nonNull)
                .toList();
    }
}

