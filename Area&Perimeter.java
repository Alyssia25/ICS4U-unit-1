// Created by: Alyssia Fung
// Created on: Sep 2025
// This program displays, the area and perimeter of a rectangle

import java.util.Scanner;

public class AreaPerimeter {
        public static void main(String[] args) {
            Scanner myobj = new Scanner(System.in);
        // enter user length and width and then calculate the area and perimeter

        System.out.println("\nDone.");

        System.out.println("Enter your length: ");
        int length = myobj.nextInt();

        System.out.println("Enter your width: ");
        int width = myobj.nextInt();

        int area = length * width;
        int perimeter = 2*(length + width);

        System.out.println("your area of the rectangle is: " +area);
        System.out.println("your perimeter of the rectangle is: " + perimeter);
        
        System.out.println("\nDone.");
    }

}
