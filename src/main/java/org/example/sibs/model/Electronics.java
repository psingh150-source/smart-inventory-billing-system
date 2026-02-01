package org.example.sibs.model;

public class Electronics extends Product {

    private int warrantyMonths;

    public Electronics(String productId, String name, double basePrice, int warrantyMonths) {
        super(productId, name, basePrice);
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() * 1.15; // 15% tax
    }

    @Override
    public String toString() {
        return getName() + " (Warranty: " + warrantyMonths + " months)";
    }
}
