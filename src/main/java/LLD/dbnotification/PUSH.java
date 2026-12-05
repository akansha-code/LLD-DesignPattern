package LLD.dbnotification;

public class PUSH implements NotificationStrategy{

    @Override
    public void send(Notification notification) {
        System.out.println("Push send to "+notification.from+" "+notification.message);
    }
}
