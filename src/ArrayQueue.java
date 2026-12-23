public class ArrayQueue {
    private final int[] queue;
    private int front;
    private int rear;


    public ArrayQueue(int capacity) {
        queue = new int[capacity];
        front = 0;
        rear = 0;
    }


    public boolean offer(int value) {
        if (rear == queue.length) {
            return false;
        }
        queue[rear] = value;
        rear++;
        return true;
    }


    public int poll() {
        if (isEmpty()) {
            return -1;
        }
        int value = queue[front];
        front++;
        return value;
    }


    public int peek() {
        if (isEmpty()) {
            return -1;
        }
        return queue[front];
    }


    public boolean isEmpty() {
        return front == rear;
    }
}
