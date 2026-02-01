package org.example.sibs.util;

public class ReceiptUtil {


        public static String maskReceiptId(String receiptId) {
            return receiptId.replaceAll("[A-Z0-9]", "X");
        }
    }
