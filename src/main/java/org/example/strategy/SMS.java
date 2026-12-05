package org.example.strategy;

public class SMS extends Notification{
    public SMS(EncryptionStrategy encryptionStrategy, CompressionStrategy compressionStrategy)
    {
        super(encryptionStrategy,compressionStrategy);
    }

    @Override
    void send()
    {

    }
}
