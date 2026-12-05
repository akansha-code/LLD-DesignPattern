package org.example;

public class OrderService {
    public void sendNotification() {
        NotificationFactory notificationFactory = new EmailFactory();
        Template template = notificationFactory.createTemplate();
        Notification notification = notificationFactory.createNotification();
        template.createTemplate();
        notification.send();
    }
}
