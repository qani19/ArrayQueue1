package ArrayQueuePackage;

public class CircularArrayQueue {

    private Job[] queue;
    private int front;
    private int size;
    private int capacity;

    public CircularArrayQueue() {
        capacity = 4;
        queue = new Job[capacity];
        front = 0;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }

    public void enqueue(Job job) {

        if (isFull()) {
            expandCapacity();
        }

        int rear = (front + size) % capacity;

        queue[rear] = job;
        size++;

        System.out.println(job.getJobId() + " added successfully.");
    }

    public Job dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return null;
        }

        Job removed = queue[front];

        queue[front] = null;

        front = (front + 1) % capacity;

        size--;

        if (size == 0) {
            front = 0;
        }

        System.out.println(removed.getJobId() + " printed successfully.");

        return removed;
    }

    public void displayAll() {

        if (isEmpty()) {
            System.out.println("No waiting print jobs.");
            return;
        }

        System.out.println("\nWaiting Print Jobs:");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            System.out.println(queue[index]);
        }
    }

    public void expandCapacity() {

        int newCapacity = capacity * 2;

        Job[] newQueue = new Job[newCapacity];

        for (int i = 0; i < size; i++) {

            newQueue[i] = queue[(front + i) % capacity];
        }

        queue = newQueue;

        capacity = newCapacity;

        front = 0;

        System.out.println("Capacity expanded to: " + capacity);
    }

    public int getCapacity() {
        return capacity;
    }

    public int getFront() {
        return front;
    }

    public int getRear() {
        if (isEmpty()) {
            return -1;
        }

        return (front + size - 1) % capacity;
    }
}
