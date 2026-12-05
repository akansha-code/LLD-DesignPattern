package LLD.dbnotification;

public class NotificationStrategyFactory {
    public static NotificationStrategy create(NotificationType type)
    {
        switch (type)
        {
            case SMS -> {
                return new SMS();
            }
            case EMAIL -> {
                return new EMAIL();
            }
            case PUSH -> {
                return new PUSH();
            }
        }

        throw new IllegalArgumentException("not a valid type");
    }
}
