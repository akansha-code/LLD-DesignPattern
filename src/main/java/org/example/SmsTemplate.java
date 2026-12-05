package org.example;

public class SmsTemplate implements Template{

    @Override
    public void createTemplate()
    {
        System.out.println("Create SMS template");
    }
}
