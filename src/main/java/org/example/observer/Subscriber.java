package org.example.observer;

public class Subscriber {
    String name;
    int id;

    Subscriber(String name, int id)
    {
        this.name = name;
        this.id = id;
    }

    public void update()
    {
        System.out.println("new video uploaded");
    }
}
