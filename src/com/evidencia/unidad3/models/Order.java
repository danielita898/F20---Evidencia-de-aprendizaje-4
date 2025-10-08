package com.evidencia.unidad3.models;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Pedido que contiene varios productos (composición).
 */
public class Order {
    private String id;
    private Customer customer;
    private List<Product> products;
    private Date createdAt;

    public Order(String id, Customer customer) {
        this.id = id;
        this.customer = customer;
        this.products = new ArrayList<>();
        this.createdAt = new Date();
    }

    public void addProduct(Product p) { products.add(p); }
    public List<Product> getProducts() { return products; }
    public Customer getCustomer() { return customer; }
    public String getId(){ return id; }
    public double getTotal(){ return products.stream().mapToDouble(Product::getPrice).sum(); }
    public Date getCreatedAt(){ return createdAt; }

    @Override
    public String toString() {
        return id + " | cliente: " + customer.getName() + " | total: $" + getTotal();
    }
}
