package LLD.dbnotification;

import java.util.HashSet;

public class User {
    private final int userId;
    private HashSet<NotificationType> optedIn = new HashSet<>();

    public User(int userId) {
        this.userId = userId;
    }

    synchronized void optIn(NotificationType type)
    {
        optedIn.add(type);
    }

    synchronized void optOut(NotificationType type)
    {
        optedIn.remove(type);
    }

    synchronized boolean isOptedIn(NotificationType type)
    {
        if(optedIn.contains(type))
        {
            return true;
        }
        return false;
    }

}
