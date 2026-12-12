package LLD.blockingQueue;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        BoundedBlockingQueue<String> blockingQueue= new BoundedBlockingQueue<>(3);

        Runnable producer = ()->{
            String name = Thread.currentThread().getName();
            try {

                for (int i = 0; i <= 5; i++) {
                    String item = name + "_" + i;
                    System.out.println("produced " + item);
                    blockingQueue.put(item);
                }
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

        Runnable consumer = ()->{
            String name = Thread.currentThread().getName();
            try
            {
                for (int i = 0; i <= 5; i++) {
                    String returned = blockingQueue.take();
                    System.out.println("returned "+returned);
                    Thread.sleep(150);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        };

       Thread t1 = new Thread(producer);

       Thread t2 = new Thread(consumer);

       t1.start();
       t2.start();

       t1.join();
       t2.join();

        System.out.println("Control back to main");
    }
}
