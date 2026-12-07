/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ass8;

/**
 *
 * @author Tameem
 */
public class Ass8 {

    public static void main(String[] args) {
       Lecturer lecturer = new Lecturer(101, "Dr. Ahmed", 8000.0, "Computer Science", 3);
        AdministrativeEmployee admin = new AdministrativeEmployee(201, "Sara", 5000.0, "Admissions", 40);

        lecturer.displayInfo();
        System.out.println("Calculated Salary: " + lecturer.calculateSalary());
        System.out.println("Salary with Bonus: " + lecturer.calculateSalary(1500.0));
        System.out.println(lecturer);

        System.out.println();

        admin.displayInfo();
        System.out.println("Calculated Salary: " + admin.calculateSalary());
        System.out.println("Salary with Bonus: " + admin.calculateSalary(500.0));
        System.out.println(admin);

        System.out.println();

        Employee empRef = new Lecturer(102, "Dr. Mona", 9000.0, "Networks", 2);
        System.out.println("Polymorphic Salary Calculation: " + empRef.calculateSalary());
    }
}
