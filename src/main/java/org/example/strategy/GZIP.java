package org.example.strategy;

public class GZIP implements CompressionStrategy{
    @Override
    public void compression() {
        System.out.println("GZIP Compression");
    }
}
