package org.example;

public class SmsNotification implements Notification{
    @Override
    public void send()
    {
        System.out.println("Send SMS");
    }
}
