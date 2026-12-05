package org.example.singleton;

public class Main {
    public static void main(String[] args) {
        Thread t1 = new Thread(()-> {
            Singleton.getInstance();
        });

        Thread t2 = new Thread(()->{
            Singleton.getInstance();
        });

        t1.start();
        t2.start();
    }
}
