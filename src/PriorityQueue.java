class Item {
    int val, priority;
    Item(int val, int priority) {
        this.val = val;
        this.priority = priority;
    }
};

public class PriorityQueue {
    public Item[] pq;
    public int size;

    PriorityQueue(int capacity) {
        this.pq = new Item[capacity];
        this.size = 0;
    }

    public void enqueue(int val, int priority) {
        this.pq[this.size++] = new Item(val, priority);
    }

    public int peek() {
        int idx = -1, maxPriority = Integer.MIN_VALUE;
        for(int i = 0; i < this.size; i++) {
            if (this.pq[i].priority > maxPriority || (this.pq[i].priority == this.pq[i].priority && this.pq[i].val > this.pq[idx].val)) {
                maxPriority = this.pq[i].priority;
                idx = i;
            }
        }
        return idx;
    }

    public void dequeue() {
        int idx = this.peek();
        if (idx != -1) {
            this.pq[idx] = this.pq[this.size - 1]; // idx = 3, size = 5
            this.size--;
        }
    }
}
