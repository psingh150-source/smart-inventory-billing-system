package org.example.sibs.model;

public abstract class Product {

    private String productId;
    private String name;
    private double basePrice;

    public Product(String productId, String name, double basePrice) {
        this.productId = productId;
        this.name = name;
        this.basePrice = basePrice;
    }


    public String getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public abstract double calculateFinalPrice();
}

