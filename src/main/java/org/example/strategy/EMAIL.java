package org.example.strategy;

public class EMAIL extends Notification{

    public EMAIL(EncryptionStrategy encryptionStrategy, CompressionStrategy compressionStrategy) {
        super(encryptionStrategy, compressionStrategy);
    }

    @Override
    void send() {

    }
}
