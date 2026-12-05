package org.example.strategy;

public class ZIP implements CompressionStrategy{

    @Override
    public void compression() {
        System.out.println("ZIP Compression");
    }
}
