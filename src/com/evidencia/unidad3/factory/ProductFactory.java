package com.evidencia.unidad3.factory;

import com.evidencia.unidad3.models.Product;

/**
 * Factory simple para crear productos según tipo.
 */
public class ProductFactory {

    public static Product createProduct(String type, String name, double price) {
        String category = "General";
        if ("book".equalsIgnoreCase(type) || "libro".equalsIgnoreCase(type)) category = "Book";
        if ("magazine".equalsIgnoreCase(type) || "revista".equalsIgnoreCase(type)) category = "Magazine";
        return new Product(name, price, category);
    }
}
