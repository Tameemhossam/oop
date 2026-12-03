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
class Bicycle extends Vehicle {
    private boolean hasBasket;

    public Bicycle(String brand, boolean hasBasket) {
        super(brand);
        this.hasBasket = hasBasket;
    }

    public boolean isHasBasket() {
        return hasBasket;
    }

    @Override
    public String getSpecs() {
        return super.getSpecs() + ", Has Basket: " + hasBasket;
    }
}

    

