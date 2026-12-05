package LLD.dbnotification;

public class NotificationService {
    public void sendNotification(Event event)
    {
        User user = event.to;
        for(NotificationType type: NotificationType.values())
        {
            if(user.isOptedIn(type))
            {
                NotificationStrategyFactory.create(type).send(new Notification(event.from, event.message));
            }
        }
    }
}
