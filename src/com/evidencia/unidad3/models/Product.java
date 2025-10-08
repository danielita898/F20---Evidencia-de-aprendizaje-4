package com.evidencia.unidad3.models;

/**
 * Representa un producto simple (componente de un pedido).
 */
public class Product {
    private static int counter = 1;
    private int id;
    private String name;
    private double price;
    private String category;

    public Product(String name, double price, String category) {
        this.id = counter++;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    // getters
    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getCategory() { return category; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + category + " | $" + price;
    }
}
