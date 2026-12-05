package LLD.dbnotification;

public class SMS implements NotificationStrategy{

    @Override
    public void send(Notification notification) {
        System.out.println("SMS send to "+notification.from+" "+notification.message);
    }
}
