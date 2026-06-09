

import java.util.Arrays;

public class NormalArrayQueue {
    private int[] items;
    private int front;
    private int rear;
    private int count;

    public NormalArrayQueue(int capacity) {
        items = new int[capacity];
    }
    // Add a condition when the Queue becomes full print msg and return
    public void enqueue(int item) {
        if (isFull()) {
            System.out.println("Queue is full. Cannot enqueue " + item);
            return;
        }
        items[rear] = item;
        rear = (rear + 1) % items.length;
        count++;
    }
    // Add a condition when the queue is empty print msg and return -1
    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot dequeue.");
            return -1;
        }
        int item = items[front];
        front = (front + 1) % items.length;
        count--;
        return item;
    }

    public int peek() { 
        if (isEmpty()) {
            System.out.println("Queue is empty. Cannot peek.");
            return -1;
        }
        return items[front];
        
    }

    public boolean isEmpty() {
       System.out.println(count);
       return count == 0;
    }

    public boolean isFull() {
        System.out.println(count);
        return count == items.length;
    }

    @Override
    public String toString() {
        return Arrays.toString(items);
    }

    public static void main(String[] args) {
        NormalArrayQueue queue = new NormalArrayQueue(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println(queue); // [10, 20, 30, 0, 0]

        System.out.println(queue.dequeue()); // 10
        System.out.println(queue.dequeue()); // 20

        System.out.println(queue); // [0, 0, 30, 0, 0]

        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println(queue); // [0, 0, 30, 40, 50]
    }
}