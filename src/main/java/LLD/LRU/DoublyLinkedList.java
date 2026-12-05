package LLD.LRU;

import java.time.Duration;

public class DoublyLinkedList<K,V>{
    final Node<K,V> head = new Node<>(null, null, 0L);
    final Node<K,V> tail = new Node<>(null,null,0L);

    DoublyLinkedList()
    {
        head.next = tail;
        tail.prev = head;
    }

    void addToStart(Node<K,V> temp)
    {
        temp.next = head.next;
        head.next.prev = temp;
        temp.prev = head;
        head.next = temp;
    }

    void remove(Node<K,V> temp)
    {
        temp.next.prev = temp.prev;
        temp.prev.next = temp.next;
    }
}
