package LLD.LRU;

import java.time.Duration;

public class Node <K, V>{
    final K key;
    V value;
    long ttl;
    Node<K,V> prev;
    Node<K,V> next;
    Node(K key, V value, long ttl)
    {
        this.key = key;
        this.value = value;
        this.ttl = ttl;
        prev = null;
        next = null;
    }
}
