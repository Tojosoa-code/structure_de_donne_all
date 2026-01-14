package SDA;

public class MySinglyLinkedListNode<T> {
    public T data;
    public MySinglyLinkedListNode<T> next;

    public MySinglyLinkedListNode(T data) {
        this.data = data;
        this.next = null;
    }
}