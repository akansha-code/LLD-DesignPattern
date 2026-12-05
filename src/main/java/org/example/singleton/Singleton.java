package org.example.singleton;

public class Singleton {

    private static Singleton obj;

    private Singleton()
    {
        System.out.println("Instance create");
    }

    public static Singleton getInstance()
    {
        if(obj == null)
        {
            synchronized (Singleton.class)
            {
                if(obj == null)
                {
                    obj = new Singleton();
                }
            }
        }
        return obj;
    }
}
