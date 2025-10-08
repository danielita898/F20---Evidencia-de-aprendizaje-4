package com.evidencia.unidad3.models;

/**
 * Cliente - subclase de User.
 */
public class Customer extends User {
    private int loyaltyPoints;

    public Customer(int id, String name, String email) {
        super(id, name, email);
        this.loyaltyPoints = 0;
    }

    public int getLoyaltyPoints() { return loyaltyPoints; }
    public void addPoints(int p) { this.loyaltyPoints += p; }

    @Override
    public String toString() {
        return getId() + " | " + getName() + " | " + getEmail() + " | puntos: " + loyaltyPoints;
    }
}
