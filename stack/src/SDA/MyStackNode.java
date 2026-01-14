package SDA;

public class MyStackNode<T> {
    T data;
    MyStackNode<T> next;

    public MyStackNode(T data) {
        this.data = data;
        this.next = null;
    }
}
