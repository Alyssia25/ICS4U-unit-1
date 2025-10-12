// Created by: Alyssia Fung
// Created on: Oct 2025
// This program displays, prints out the average of the 5 integer and prints out the 5 integer 

#include <iostream>
#include <vector>
#include <numeric>

int main() {
    // Create a vector of size 5
    std::vector<int> numbers(5);

    //Ask user for 5 numbers to place in the vector
    std::cout << "please enter 5 number: " << std::endl;
    for (int i =0; i < 5; ++i) {
        std::cout <<"Enter number " << (i + 1) << ": ";
        std::cin >> numbers[i];
    }

    // Calculate the sum and average
    double sum = std::accumulate(numbers.begin(), numbers.end(), 0.0);
    double average = sum / static_cast<double>(numbers.size());

    //Print the average
    std::cout << "The average of the numbers is: " << average << std::endl;

    // Print out the vector
    std::cout << "The number array are: ";
    for (int i = 0; i < numbers.size(); ++i) {
        std::cout << numbers[i] << " ";
    }
    std::cout << std::endl;

    return 0;
}