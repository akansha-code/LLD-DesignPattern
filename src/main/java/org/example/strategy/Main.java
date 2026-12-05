package org.example.strategy;

public class Main {
    public static void main(String[] args) {
        Notification notification = new EMAIL(new AESEncryption(), new ZIP());
        notification.encrypt();
        notification.compress();

        Notification notification1 = new EMAIL(new AESEncryption(), new GZIP());
        notification1.encrypt();
        notification1.compress();

        Notification notification2 = new EMAIL(new RSAEncryption(), new ZIP());
        notification2.encrypt();
        notification2.compress();
    }
}
