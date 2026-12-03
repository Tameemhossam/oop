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
    class Car extends Vehicle {
    private int numDoors;

    public Car(String brand, int numDoors) {
        super(brand);
        this.numDoors = numDoors;
    }

    public int getNumDoors() {
        return numDoors;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Number of Doors: " + numDoors;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;

        if (!(o instanceof Car))
            return false;

        Car c = (Car) o;

        return brand.equals(c.brand) && numDoors == c.numDoors;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(brand, numDoors);
    }
}
