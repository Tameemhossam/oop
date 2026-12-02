/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ass7p3;

import java.util.Scanner;

/**
 *
 * @author Tameem
 */
public class Ass7p3 {

    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of movies: ");
        int n = input.nextInt();
        input.nextLine();

        Movie[] movies = new Movie[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Movie " + (i + 1) + ":");
            System.out.print("Title: ");
            String title = input.nextLine();

            System.out.print("Director: ");
            String director = input.nextLine();

            System.out.print("Rating (0 to 10): ");
            double rating = input.nextDouble();
            input.nextLine();

            movies[i] = new Movie(title, director, rating);
        }

        if (n > 0) {
            System.out.print("\nEnter movie number (1 to " + n + ") to update rating: ");
            int index = input.nextInt() - 1;

            System.out.print("Enter new rating (0 to 10): ");
            double newRating = input.nextDouble();

            if (index >= 0 && index < n) {
                movies[index].updateRating(newRating);
            }
        }}}
