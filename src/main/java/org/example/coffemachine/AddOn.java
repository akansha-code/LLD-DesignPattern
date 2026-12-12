package org.example.coffemachine;

abstract class AddOn implements Beverage{
    Beverage beverage;
    AddOn(Beverage b)
    {
        this.beverage = b;
    }
}
