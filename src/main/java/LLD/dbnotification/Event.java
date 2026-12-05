package LLD.dbnotification;

public class Event {
    String from;
    User to;
    String message;

    public Event(String from, User to, String message) {
        this.from = from;
        this.to = to;
        this.message = message;
    }

}
