package org.example.coffemachine;

public class Main {
    public static void main(String[] args) {
       Beverage b = new Milk(new Water());
        System.out.println(b.getDescription());
        System.out.println(b.cost());

    }
}
