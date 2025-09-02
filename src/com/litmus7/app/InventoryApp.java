package com.litmus7.app;

import com.litmus7.controller.InventoryController;


public class InventoryApp {
    public static void main(String[] args) {
        InventoryController controller = new InventoryController();

        System.out.println("Starting multi-threaded processing...");

        int processedCount = controller.triggerPhase2Processing();

        System.out.println("processing finished.");
        System.out.println("Total files submitted: " + processedCount);
    }
}
