// Created by: Alyssia Fung
// Created on: Oct 2025
// This program displays, prints out the time to microwave 1 to 3 food

#include <iostream>
#include <string>
#include <limits>

int main() {
    int choice;
    std::string selectedItem = "";
    double baseTimeInSeconds = 0;
    int quantity = 0;

    // Get item choice with error checking
    while (true) {
        std::cout << "Select an item to heat:" << std::endl;
        std::cout << "1. Sub (1 minute)" << std::endl;
        std::cout << "2. Pizza (45 seconds)" << std::endl;
        std::cout << "3. Soup (1 minute 45 seconds)" << std::endl;
        std::cout << "Enter the number of your choice: ";

        if (std::cin >> choice) {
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
                    std::cout << "Invalid choice. Please enter 1, 2, or 3." << std::endl;
                    continue; // Go back to the start of the loop
            }
            break; // Exit the loop on valid choice
        } else {
            std::cout << "Invalid input. Please enter a valid number." << std::endl;
            std::cin.clear();
            std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
        }
    }

    // Get quantity
    while (true) {
        std::cout << "Enter the quantity: ";
        if (std::cin >> quantity) {
            std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
            break;
        } else {
            std::cout << "Invalid input. Please enter a valid number." << std::endl;
            std::cin.clear();
            std::cin.ignore(std::numeric_limits<std::streamsize>::max(), '\n');
        }
    }

    double timeMultiplier = 1.0;
    if (quantity == 2) {
        timeMultiplier = 1.5;
    } else if (quantity == 3) {
        timeMultiplier = 2.0;
    }

    double totalTimeInSeconds = baseTimeInSeconds * timeMultiplier;
    int minutes = static_cast<int>(totalTimeInSeconds / 60);
    int seconds = static_cast<int>(totalTimeInSeconds) % 60;

    std::cout << "\nCalculation Result" << std::endl;
    std::cout << "Item: " << selectedItem << std::endl;
    std::cout << "Quantity: " << quantity << std::endl;
    std::cout << "Total heating time: " << minutes << " minutes and " << seconds << " seconds" << std::endl;

    return 0;
}
