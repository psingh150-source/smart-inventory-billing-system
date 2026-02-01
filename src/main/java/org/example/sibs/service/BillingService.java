package org.example.sibs.service;
import org.example.sibs.model.Product;
import org.example.sibs.util.ReceiptUtil;

import java.text.DecimalFormat;
import java.util.UUID;

public class BillingService {

            private static final DecimalFormat df = new DecimalFormat("#0.00");

            public void generateReceipt(Product product, int qty, double totalAmount) {

                System.out.println("-------------------------------------------");
                System.out.println("          J-TECH RETAIL INVOICE");
                System.out.println("-------------------------------------------");
                System.out.println("ID      NAME      QTY   PRICE     TOTAL");

                System.out.printf(
                        "%-6s %-9s %-5d ₹%-8s ₹%-8s%n",
                        product.getProductId(),
                        product.getName(),
                        qty,
                        df.format(product.getBasePrice()),
                        df.format(totalAmount)
                );

                System.out.println("-------------------------------------------");
                System.out.println("GRAND TOTAL: ₹" + df.format(totalAmount));

                String receiptId = "REC-" + UUID.randomUUID().toString().substring(0, 6);
                System.out.println("Receipt ID: " + ReceiptUtil.maskReceiptId(receiptId));
            }
        }
