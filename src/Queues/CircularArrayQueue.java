package Queues;

public class CircularArrayQueue<T> {
    private int front, rear, count;
    private final static int DEFAULT_CAPACITY = 2;
    private T[] queue;

    public CircularArrayQueue(int initialCapacity) {
        front = rear = count = 0;
        queue = (T[]) new Object[initialCapacity];
    }

    public CircularArrayQueue() {
        this(DEFAULT_CAPACITY);
    }

    //operations
    //isFull
    public boolean isFull() {
        return count == queue.length;
    }

    //isEmpty
    public boolean isEmpty() {
        return count == 0;
    }

    //size
    public int size() {
        return count;
    }

    //first element
    public T first() {
        if (isEmpty())
            return null;
        return queue[front];
    }

    //enqueue
    public void enqueue(T element) {
        if (isFull())
            expandCapacity();
        queue[rear] = element;
        rear = (rear + 1) % queue.length;
        count++;
    }

    //expand capacity
    private void expandCapacity() {
        T[] larger = (T[]) new Object[queue.length * 2];
        for (int scan = 0; scan < count; scan++) {
            larger[scan] = queue[front];
            front = (front + 1) % queue.length;
        }

        front = 0;
        rear = count;
        queue = larger;

        System.out.println("expanded!");
    }

    //dequeue
    public T dequeue(){
        if(isEmpty())
            return null;
        T removed = queue[front];
        queue[front] = null;
        count--;
        return removed;
    }
    //display elements
    public void displayElements(){
        if(isEmpty()){
            System.out.println("queue is Empty!");
            return ;
        }
        int index = front;
        for (int scan = 0; scan < count; scan++) {
            System.out.println(queue[index]);
            index = (index + 1) % queue.length;
        }
    }

    //main method
    static void main() {
        CircularArrayQueue<String> degmo = new CircularArrayQueue<>();
        degmo.enqueue("waaberi");
        degmo.enqueue("Hodan");
        degmo.enqueue("howlwadaag");
        degmo.enqueue("Hiliwaa");
        degmo.enqueue("shibis");
        degmo.displayElements();
    }
}
