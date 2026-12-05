package org.example.observer;

import java.util.ArrayList;
import java.util.List;

public class Producer {
    List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber subscriber)
    {
        subscribers.add(subscriber);
    }

    public void notifySubscriber()
    {
        for(Subscriber subscriber: subscribers)
        {
            subscriber.update();
        }
    }

    public void uploadVideo()
    {
        notifySubscriber();
    }
}
