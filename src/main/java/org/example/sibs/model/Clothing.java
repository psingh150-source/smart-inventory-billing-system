package org.example.sibs.model;

public class Clothing extends Product {

    private String size;
    private String material;

    public Clothing(String productId, String name, double basePrice, String size, String material) {
        super(productId, name, basePrice);
        this.size = size;
        this.material = material;
    }

    @Override
    public double calculateFinalPrice() {
        return getBasePrice() * 0.90; // 10% discount
    }

    @Override
    public String toString() {
        return getName() + " (Size: " + size + ", Material: " + material + ")";
    }
}

