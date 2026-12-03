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
public class JavaApplication105 {
    
 public static void processEmployee(Empolyee emp) {

        System.out.println(emp.getDetails());
        System.out.println("Pay: " + emp.calculatePay());

        if (emp instanceof Manager) {
            Manager m = (Manager) emp;
            System.out.println("Department: " + m.getDepartment());
        }

        if (emp instanceof Developer) {
            Developer d = (Developer) emp;
            System.out.println("Programming Language: " + d.getProgrammingLanguage());
        }

        System.out.println("------------------------");
    }

    public static void main(String[] args) {

        Empolyee emp = new Empolyee("Ahmed", 10000);

       Manager manager = new Manager("Ahmed", 15000, "IT", 3000);

        Developer dev1 = new Developer("Java", "mohamed", 12000);
        Developer dev2 = new Developer("c++" , "Tameem", 12000 );

        processEmployee(emp);
        processEmployee(manager);
        processEmployee(dev1);

        System.out.println("Reference Comparison (==): " + (dev1 == dev2));

        System.out.println("Content Comparison (equals): " + dev1.equals(dev2));
    }
}
