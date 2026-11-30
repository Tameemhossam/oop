/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication80;


public class Manager extends Empolyee {
    private String department;

    public Manager(String department, String Name, double Salary) {
        super(Name, Salary);
        this.department = department;
    }
    @Override
 public void displayinfo(){
        System.out.println("Department : " + department);}

    public String getDepartment() {
        return department;
    }
 
}
