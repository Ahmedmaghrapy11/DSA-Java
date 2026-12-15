import java.util.*;

public class PriorityQueueLinkedList {

    private Node head;

    public PriorityQueueLinkedList() {
        this.head = null;
    }
    
    public boolean isEmpty() {
        return this.head == null;
    }
    
    public int peek() {
        if (this.isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty.");
        }
        return this.head.data;
    }
    
    public int dequeue() {
        if (this.isEmpty()) {
            throw new NoSuchElementException("Priority queue is empty.");
        }
        int data = head.data;
        this.head = this.head.next;
        return data;
    }
    
    public void enqueue(int d, int p) {
        Node newNode = new Node(d, p);

        // CASE.1 if the inserted node will be the head (Empty list).
        if (this.head == null) {
            this.head = newNode;
            return;
        }

        // CASE.2 the inserted node has higher priority than the head.
        if (this.head.priority > p) {
            newNode.next = this.head;
            this.head = newNode;
            return;
        }

        // CASE.3 traverse to find the insertion point.
        Node current = this.head;
        while (current.next != null && current.next.priority <= p) {
            current = current.next;
        }

        // insert after traversing through the list.
        newNode.next = current.next;
        current.next = newNode;
    }

    static class Node {
        int data;
        int priority;
        Node next;

        Node(int data, int priority) {
            this.data = data;
            this.priority = priority;
            this.next = null;
        }
    }
}
