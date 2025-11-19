package com.aa.week11.inventory;

import java.util.HashMap;
import java.util.Map;

public class InventoryMgmt {

    // Shared inventory: productId -> quantity
    private Map<String, Integer> inventory = new HashMap<>();

    // Add stock (thread-safe)
    public synchronized void addStock(String productId, int quantity) {
        int currentQty = inventory.getOrDefault(productId, 0);
        int newQty = currentQty + quantity;
        inventory.put(productId, newQty);

        System.out.println(Thread.currentThread().getName()
                + " ADD " + quantity + " of " + productId
                + " | New stock = " + newQty);
    }

    // Remove stock (thread-safe) – prevent negative inventory
    public synchronized boolean removeStock(String productId, int quantity) {
        int currentQty = inventory.getOrDefault(productId, 0);

        if (quantity > currentQty) {
            System.out.println(Thread.currentThread().getName()
                    + " TRY REMOVE " + quantity + " of " + productId
                    + " | FAILED (only " + currentQty + " in stock)");
            return false;
        }

        int newQty = currentQty - quantity;
        inventory.put(productId, newQty);

        System.out.println(Thread.currentThread().getName()
                + " REMOVE " + quantity + " of " + productId
                + " | New stock = " + newQty);
        return true;
    }

    // Helper for final report
    public synchronized int getStock(String productId) {
        return inventory.getOrDefault(productId, 0);
    }

    public synchronized void printInventory() {
        System.out.println("\n=== FINAL INVENTORY ===");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
}

