package com.evidencia.unidad3.singleton;

import com.evidencia.unidad3.models.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Singleton que administra datos del sistema (productos, clientes, pedidos).
 */
public class SystemManager {
    private static SystemManager instance;
    private List<Product> products;
    private List<Customer> customers;
    private List<Order> orders;

    private SystemManager() {
        products = new ArrayList<>();
        customers = new ArrayList<>();
        orders = new ArrayList<>();
    }

    public static synchronized SystemManager getInstance() {
        if (instance == null) {
            instance = new SystemManager();
        }
        return instance;
    }

    public void addProduct(Product p) { products.add(p); }
    public void addCustomer(Customer c) { customers.add(c); }
    public void addOrder(Order o) { orders.add(o); }

    public List<Product> getProducts() { return Collections.unmodifiableList(products); }
    public List<Customer> getCustomers() { return Collections.unmodifiableList(customers); }
    public List<Order> getOrders() { return Collections.unmodifiableList(orders); }
}
