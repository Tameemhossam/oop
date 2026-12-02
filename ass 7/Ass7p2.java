/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ass7p2;

import java.util.Scanner;

/**
 *
 * @author Tameem
 */
public class Ass7p2 {

    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of employees: ");
        int n = input.nextInt();
        input.nextLine();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Employee " + (i + 1) + ":");
            System.out.print("Name: ");
            String name = input.nextLine();

            System.out.print("ID: ");
            int id = input.nextInt();

            System.out.print("Salary: ");
            double salary = input.nextDouble();
            input.nextLine();

            employees[i] = new Employee(name, id, salary);
        }

        if (n > 0) {
            System.out.print("\nEnter employee number (1 to " + n + ") to increase salary: ");
            int index = input.nextInt() - 1;

            System.out.print("Enter percentage increase: ");
            double percentage = input.nextDouble();

            if (index >= 0 && index < n) {
                employees[index].increaseSalary(percentage);
            }
        }

        System.out.println("\nEmployees Information:");
        for (int i = 0; i < n; i++) {
            System.out.println("Name: " + employees[i].getEmployeeName()
                    + ", ID: " + employees[i].getEmployeeID()
                    + ", Salary: " + employees[i].getSalary()
                    + ", High Salary (> 10000): " + employees[i].isHighSalary());
        }
    }
}