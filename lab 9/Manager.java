/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication105;

/**
 *
 * @author STUDENT
 */
public class Manager extends Empolyee {

    private String department;
    private double bonus;

    public Manager(String name, double baseSalary, String department, double bonus) {
        super(name, baseSalary);
        this.department = department;
        this.bonus = bonus;
    }

    @Override
    public double calculatePay() {
        return basesalary + bonus;
    }

    @Override
    public String getDetails() {
        return super.getDetails() + ", Department: " + department + ", Bonus: " + bonus;
    }

    public String getDepartment() {
        return department;
    }
}