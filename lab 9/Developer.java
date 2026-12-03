/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication105;

import java.util.Objects;

/**
 *
 * @author STUDENT
 */
public class Developer extends Empolyee {
    private String programmingLanguage;

    public Developer(String programmingLanguage, String Name, double basesalary) {
        super(Name, basesalary);
        this.programmingLanguage = programmingLanguage;
    }
    
    @Override
  public double calculatePay(){
      return basesalary * 1.10 ;
  }

    @Override
    public String getDetails() {
        super.getDetails();
        return "Developer{" + "programmingLanguage=" + programmingLanguage + '}';
    }
    @Override
    public boolean  equals(Object o) {
        if (o instanceof Developer) {
            Developer d=  (Developer)o;
            return this.programmingLanguage.contains(d.programmingLanguage) && this.basesalary == d.basesalary;
        }
        else 
            return false;
    }

    public String getProgrammingLanguage() {
        return "Developer{" + "programmingLanguage=" + programmingLanguage + '}';
    }
}
