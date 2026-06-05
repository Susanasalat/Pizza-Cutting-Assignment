/*
 * Name: Susan Asaalat
 * Date: June 3, 2026
 * Description: This program asks the user for a pizza diameter,
 * calculates how many slices the pizza should be cut into,
 * and calculates the area of each slice.
 */

import java.util.Scanner;

public class PizzaCutting {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double diameter;
        int slices = 0;

        System.out.print("Please enter the diameter of your pizza: ");

        if (input.hasNextDouble()) {
            diameter = input.nextDouble();

            if (diameter >= 6 && diameter < 8) {
                slices = 4;
            } else if (diameter >= 8 && diameter < 12) {
                slices = 6;
            } else if (diameter >= 12 && diameter < 14) {
                slices = 8;
            } else if (diameter >= 14 && diameter < 16) {
                slices = 10;
            } else if (diameter >= 16 && diameter < 20) {
                slices = 12;
            } else if (diameter >= 20 && diameter <= 24) {
                slices = 16;
            } else {
                System.out.println("Error: Pizza must have a diameter in the range of 6\" to 24\" inclusive! Please try again.");
                input.close();
                return;
            }

            double radius = diameter / 2;
            double pizzaArea = Math.PI * radius * radius;
            double sliceArea = pizzaArea / slices;

            System.out.printf("A %.2f\" pizza will yield %d slices.%n", diameter, slices);
            System.out.printf("Each slice will have an area of %.2f square inches.%n", sliceArea);

        } else {
            System.out.println("Error: Please enter a numeric value only.");
        }

        input.close();
    }
}