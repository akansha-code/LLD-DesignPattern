package LLD.LRU;

import java.time.Duration;
import java.util.HashMap;
import java.util.Optional;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class LruCache<K,V> implements Cache<K,V>{
    HashMap<K,Node<K,V>> LruMap = new HashMap<>();
    final int capacity;
    final long defaultTTL;
    DoublyLinkedList<K,V> dll = new DoublyLinkedList<>();
    ReentrantLock lock = new ReentrantLock();

    public LruCache(long defaultTTL, int capacity) {
        if(capacity<=0)
            throw new IllegalArgumentException("Capacity should be greater then 0");
        this.defaultTTL = defaultTTL;
        this.capacity = capacity;
    }

    @Override
    public Optional<V> get(K key) {
        lock.lock();
        try
        {
            Node<K,V> n = LruMap.get(key);
            if(n==null)
                return Optional.empty();
            if(isExpired(n))
            {
                dll.remove(n);
                LruMap.remove(n.key);
                return Optional.empty();
            }
            dll.remove(n);
            dll.addToStart(n);
            return Optional.of(n.value);
        }
        finally {
            lock.unlock();
        }
    }

    public boolean isExpired(Node<K,V> node)
    {
        return System.currentTimeMillis()>= node.ttl;
    }

    @Override
    public void put(K key, V value, long ttl) {
        lock.lock();
        try
        {
            Node<K,V> node = LruMap.get(key);
            if(node !=null)
            {
                node.value = value;
                node.ttl = System.currentTimeMillis()+ttl;
                //LruMap.put(key)
                dll.remove(node);
                dll.addToStart(node);
                return;
            }
            if(capacity==LruMap.size())
            {
                Node<K,V> temp = dll.tail.prev;
                dll.remove(temp);
                LruMap.remove(temp.key);
            }
            Node<K,V> newNode = new Node<>(key,value,ttl+System.currentTimeMillis());
            LruMap.put(key,newNode);
            dll.addToStart(newNode);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public void put(K key, V value) {
        lock.lock();
        try {
            this.put(key, value, defaultTTL);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public void remove(K key) {
        lock.lock();
        try {
            Node<K,V> node = LruMap.get(key);
            dll.remove(node);
            LruMap.remove(key);
        }
        finally {
            lock.unlock();
        }
    }

    @Override
    public int size() {
        lock.lock();
        try
        {
           return LruMap.size();
        }
        finally {
            lock.unlock();
        }
    }
}
