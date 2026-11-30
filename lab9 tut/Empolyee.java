/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication80;


public class Empolyee {
    protected String Name;
    protected double Salary;

    public void setName(String Name) {
        this.Name = Name;
    }

    public void setSalary(double Salary) {
        this.Salary = Salary;
    }

    public String getName() {
        return Name;
    }

    public double getSalary() {
        return Salary;
    }

    public Empolyee(String Name, double Salary) {
        this.Name = Name;
        this.Salary = Salary;
    }
    protected void displayinfo(){
        System.out.println("Empolyee Name: " + Name + "Salary: " + Salary );}
}
