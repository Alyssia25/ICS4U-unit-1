// Created by: Alyssia Fung
// Created on: Oct 2025
// This program displays, prints out the time to microwave 1 to 3 food

import java.util.InputMismatchException;
import java.util.Scanner;

public class MicrowaveTimeCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String selectedItem = "";
        double baseTimeInSeconds = 0;
        int quantity = 0;

        // Get item choice with error checking
        while (true) {
            System.out.println("Select an item to heat:");
            System.out.println("1. Sub (1 minute)");
            System.out.println("2. Pizza (45 seconds)");
            System.out.println("3. Soup (1 minute 45 seconds)");
            System.out.print("Enter the number of your choice: ");

            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume newline

                switch (choice) {
                    case 1:
                        selectedItem = "Sub";
                        baseTimeInSeconds = 60;
                        break;
                    case 2:
                        selectedItem = "Pizza";
                        baseTimeInSeconds = 45;
                        break;
                    case 3:
                        selectedItem = "Soup";
                        baseTimeInSeconds = 105;
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter 1, 2, or 3.");
                        continue; // Go back to the start of the loop
                }

                // Get quantity
                System.out.print("Enter the quantity: ");
                quantity = scanner.nextInt();
                scanner.nextLine(); // consume newline
                break; // Exit the loop
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine(); // clear the invalid input
            }
        }

        double timeMultiplier = 1.0;
        if (quantity == 2) {
            timeMultiplier = 1.5;
        } else if (quantity =< 3) {
            timeMultiplier = 2.0;
        }

        double totalTimeInSecond = baseTimeInSeconds * timeMultiplier;
        int minutes = (int) totalTimeInSecond / 60;
        int seconds = (int) totalTimeInSecond % 60;

        System.out.println("\nCalculation Result");
        System.out.println("Item: " + selectedItem);
        System.out.println("Quantity: " + quantity);
        System.out.println("Total heating time: " + minutes + " minutes and " + seconds + " seconds");

        scanner.close();
    }
}
