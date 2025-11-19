package com.aa.week11.inventory;

public class DriverClass {

    public static void main(String[] args) {

        InventoryMgmt inventory = new InventoryMgmt();

        // Initial stock
        inventory.addStock("P001", 100);

        // --- Tasks (Runnables) ---

        // Online sales
        Runnable onlineSalesTask = () -> {
            for (int i = 0; i < 5; i++) {
                inventory.removeStock("P001", 15);
                sleep(300);
            }
        };

        // In-store sales
        Runnable storeSalesTask = () -> {
            for (int i = 0; i < 5; i++) {
                inventory.removeStock("P001", 10);
                sleep(250);
            }
        };

        // Warehouse restocking
        Runnable restockTask = () -> {
            for (int i = 0; i < 5; i++) {
                inventory.addStock("P001", 20);
                sleep(400);
            }
        };

        // --- Threads (at least 3) ---

        Thread t1 = new Thread(onlineSalesTask, "Online-Sales-Thread");
        Thread t2 = new Thread(storeSalesTask, "Store-Sales-Thread");
        Thread t3 = new Thread(restockTask, "Restock-Thread");

        // Start threads
        t1.start();
        t2.start();
        t3.start();

        // Wait for threads to finish (safer than stop())
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Final inventory report
        inventory.printInventory();
        System.out.println("Final stock for P001 = " + inventory.getStock("P001"));
    }

    // Small helper method for sleep
    private static void sleep(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
