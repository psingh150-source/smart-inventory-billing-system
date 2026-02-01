package org.example.sibs.service;

import org.example.sibs.model.Product;
import java.util.HashMap;
import java.util.Map;

public class InventoryService {

        private Map<String, Product> productMap = new HashMap<>();
        private Map<String, Integer> stockMap = new HashMap<>();

        public void addProduct(Product product, int quantity) {
            productMap.put(product.getProductId(), product);
            stockMap.put(product.getProductId(), quantity);
        }

        public Product getProduct(String productId) {
            return productMap.get(productId);
        }

        public boolean isInStock(String productId, int requiredQty) {
            return stockMap.getOrDefault(productId, 0) >= requiredQty;
        }

        public void updateStock(String productId, int soldQty) {
            stockMap.put(productId, stockMap.get(productId) - soldQty);
        }

        public void showLowStockAlert() {
            for (Map.Entry<String, Integer> entry : stockMap.entrySet()) {
                if (entry.getValue() < 3) {
                    System.out.println(
                            "⚠ Low stock alert: " +
                                    productMap.get(entry.getKey()).getName() +
                                    " (Remaining: " + entry.getValue() + ")"
                    );
                }
            }
        }
    }


