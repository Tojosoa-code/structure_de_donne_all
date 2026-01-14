package SDA;

public class MyQueueNode<T> {
    T data;
    MyQueueNode<T> next;
    public MyQueueNode(T data) {
        this.data = data;
        this.next = null;
    }
}