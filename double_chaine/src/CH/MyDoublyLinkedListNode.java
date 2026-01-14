package CH;

public class MyDoublyLinkedListNode<T> {
    public T data;
    public MyDoublyLinkedListNode<T> prev;
    public MyDoublyLinkedListNode<T> next;

    public MyDoublyLinkedListNode(T data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}