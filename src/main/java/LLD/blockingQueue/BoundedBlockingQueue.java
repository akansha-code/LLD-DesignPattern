package LLD.blockingQueue;

import java.util.ArrayDeque;
import java.util.Queue;

public class BoundedBlockingQueue <T>{
    int capacity;
    Queue<T> queue = new ArrayDeque<>();

    BoundedBlockingQueue(int capacity)
    {
        this.capacity = capacity;
    }

    public synchronized void put(T val) throws InterruptedException
    {
        while(queue.size()==capacity)
        {
            wait();
        }
        queue.offer(val);
        notifyAll();
    }

    public synchronized T take() throws InterruptedException {
        while(queue.isEmpty())
        {
            wait();
        }
        T val = queue.poll();
        notifyAll();
        return val;
    }

    public synchronized int size()
    {
        return queue.size();
    }
}
