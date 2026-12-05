package org.example.observer;

public class Main {
    public static void main(String[] args) {
        Subscriber s1 = new Subscriber("Ashu",1);
        Subscriber s2 = new Subscriber("Raju",2);

        Producer producer = new Producer();
        producer.subscribe(s1);
        producer.subscribe(s2);
        producer.uploadVideo();
    }
}
