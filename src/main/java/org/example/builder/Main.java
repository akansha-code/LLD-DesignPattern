package org.example.builder;

public class Main {
    public static void main(String[] args)
    {
        User.UserBuilder userbuilder = new User.UserBuilder().setAge(30).setEmail("hello@g")
                ;
        User user = userbuilder.build(userbuilder);
        System.out.println(""+user);

    }
}
