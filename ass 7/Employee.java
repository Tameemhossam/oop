/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ass7p2;

/**
 *
 * @author Tameem
 */
public class Employee {
private String employeeName;
    private int employeeID;
    private double salary;

    public Employee() {
        this.employeeName = "";
        this.employeeID = 0;
        this.salary = 0.0;
    }

    public Employee(String employeeName, int employeeID, double salary) {
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.salary = salary;
    }

    public void increaseSalary(double percentage) {
        salary += salary * (percentage / 100.0);
    }

    public boolean isHighSalary() {
        return salary > 10000;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public int getEmployeeID() {
        return employeeID;
    }

    public double getSalary() {
        return salary;
    }
}