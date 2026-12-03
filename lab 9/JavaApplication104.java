/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication104;

/**
 *
 * @author STUDENT
 */
public class JavaApplication104 {

    /**
     * @param args the command line arguments
     */
      public static void inspectVehicle(Vehicle v) {
        System.out.println(v.getSpecs());

        if (v instanceof Car) {
            Car c = (Car) v;
            System.out.println("Number of Doors: " + c.getNumDoors());
        } 
        else if (v instanceof Bicycle) {
            Bicycle b = (Bicycle) v;
            System.out.println("Has Basket: " + b.isHasBasket());
        } 
        else {
            System.out.println("Unknown Vehicle Type");
        }
        }
        public static void main(String[] args) {
        // TODO code application logic here

        Car car1 = new Car("BMW", 4);
        Car car2 = new Car("BMW", 4);

        Bicycle bicycle = new Bicycle("Giant", true);

        inspectVehicle(car1);
        inspectVehicle(bicycle);

        System.out.println("Using == : " + (car1 == car2));
        System.out.println("Using equals() : " + car1.equals(car2));
        
    }

    }
