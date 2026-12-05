package org.example.decorator;

public abstract class PizzaDecorator implements Pizza {
    Pizza pizza;

    PizzaDecorator(Pizza pizza)
    {
        this.pizza = pizza;
    }
}
