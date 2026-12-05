package org.example.decorator;

public class Main {
    public static void main(String[] args) {
        Pizza pizza = new MargheritaPizza();
        System.out.println(pizza.getDescription() + " "+pizza.getCost());

        pizza = new CheezePizza(pizza);
        System.out.println(pizza.getDescription() + " "+pizza.getCost());

    }
}
