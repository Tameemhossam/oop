/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ass7p1;

import java.util.Scanner;

/**
 *
 * @author Tameem
 */
public class Ass7p1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter rectangle length: ");
        double length = input.nextDouble();

        System.out.print("Enter rectangle width: ");
        double width = input.nextDouble();

        Rectangle rect = new Rectangle(length, width);

        System.out.println("\nRectangle Information:");
        System.out.println("Length: " + rect.getLength());
        System.out.println("Width: " + rect.getWidth());
        System.out.println("Area: " + rect.calculateArea());
        System.out.println("Is Square: " + rect.isSquare());
    }
}