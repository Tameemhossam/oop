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
public class Empolyee {
    protected String Name;
    protected double basesalary;

    public Empolyee(String Name, double basesalary) {
        this.Name = Name;
        this.basesalary = basesalary;
    }
    public double calculatePay(){
        return basesalary;
    }
    public double calculatepay(double bonues){
        basesalary *= bonues;
        return basesalary;
    }
    public String getDetails() {
        return "Empolyee{" + "Name=" + Name + ", basesalary=" + basesalary + '}';
    }
    
}
