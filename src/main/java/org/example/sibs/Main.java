package org.example.sibs;
import org.example.sibs.model.*;
import org.example.sibs.service.*;
import org.example.sibs.util.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

                InventoryService inventoryService = new InventoryService();
                BillingService billingService = new BillingService();

        inventoryService.addProduct(
                new Electronics("E-101", "Laptop", 1000, 12), 5);

        inventoryService.addProduct(
                new Electronics("E-102", "Smartphone", 600, 18), 8);

        inventoryService.addProduct(
                new Electronics("E-103", "Headphones", 120, 6), 15);

        inventoryService.addProduct(
                new Clothing("C-202", "Jeans", 50, "M", "Denim"), 10);

        inventoryService.addProduct(
                new Clothing("C-203", "T-Shirt", 25, "L", "Cotton"), 20);

        inventoryService.addProduct(
                new Clothing("C-204", "Jacket", 90, "XL", "Leather"), 4);

        inventoryService.addProduct(
                new Clothing("C-205", "Shoes", 70, "42", "Synthetic"), 6);


        Scanner sc = new Scanner(System.in);

                System.out.print("Enter Product ID: ");
                String productId = sc.nextLine().toUpperCase();

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                Product product = inventoryService.getProduct(productId);

                if (product == null) {
                    System.out.println("Error: Product " + productId + " not found in catalog.");
                    return;
                }

                if (!inventoryService.isInStock(productId, qty)) {
                    System.out.println("Error: Insufficient stock.");
                    return;
                }

                double totalAmount = product.calculateFinalPrice() * qty;

                inventoryService.updateStock(productId, qty);
                billingService.generateReceipt(product, qty, totalAmount);
                inventoryService.showLowStockAlert();
            }
        }
