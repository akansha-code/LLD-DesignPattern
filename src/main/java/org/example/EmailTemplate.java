package org.example;

public class EmailTemplate implements Template{
    @Override
    public void createTemplate()
    {
        System.out.println("Email Notification");
    }
}
