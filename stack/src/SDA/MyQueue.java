package SDA;

public class MyQueue<T> {
    private MyQueueNode<T> front;
    private MyQueueNode<T> rear;
    private int size;

    public MyQueue() {
        this.front = null;
        this.rear = null;
        this.size = 0;
    }

    public void enqueue(T value) {
        MyQueueNode<T> newNode = new MyQueueNode<T>(value);
        if (isEmpty()) {
            this.front = this.rear = newNode;
        } else {
            this.rear.next = newNode;
            this.rear = newNode;
        }
        this.size++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("File vide");
        }
        T value = this.front.data;
        this.front = this.front.next;
        if (this.front == null) {
            this.rear = null;
        }
        this.size--;
        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("File vide");
        }
        return this.front.data;
    }

    public boolean isEmpty() {
        return this.front == null;
    }

    public int size() {
        return this.size;
    }

    public void clear() {
        this.front = this.rear = null;
        this.size = 0;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("File vide");
            return;
        }

        MyQueueNode<T> current = this.front;
        System.out.print("Contenu de la file : ");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}