package LLD.dbnotification;

public class EMAIL implements NotificationStrategy{

    @Override
    public void send(Notification notification) {
        System.out.println("Email send to "+notification.from+" "+notification.message);
    }
}
