// Created by: Alyssia Fung
// Created on: Oct 2025
// This program displays, prints out the average of the 5 integer and prints out the 5 integer 

import java.util.Scanner;
import java.util.Arrays

public class integer {
    public static void main(String[] args) {
        // Creates an empty Array of size 5
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[5];
        int sum = 0;

        // Asks the user for 5 numbers to place in the array

        System.out.println("Please enter 5 number: ");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
            sum += number[i];
        }

        // calculate the average
        double average = (double) sum / numbers.length;
        System.out.println("The average of the numbers is: " + average);

        //Print out the array
        System.out.print("The number array are: ");
        for (int i = 0; i < number.length; i++) {
            System.out.print(number[i] + " ");
        }
        System.out.println;

        // close the scanner
        scanner.close();
    }
}
