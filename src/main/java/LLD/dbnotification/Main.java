package LLD.dbnotification;

public class Main {
    public static void main(String[] args) {
        User user = new User(1);
        user.optIn(NotificationType.EMAIL);
        user.optIn(NotificationType.SMS);
        Event event = new Event("Ashu",user,"Hey there");
        NotificationService notificationService = new NotificationService();
        notificationService.sendNotification(event);
        user.optOut(NotificationType.EMAIL);
        notificationService.sendNotification(event);
    }
}
