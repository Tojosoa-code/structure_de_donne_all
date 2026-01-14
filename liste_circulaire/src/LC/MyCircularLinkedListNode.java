package LC;

public class MyCircularLinkedListNode<T> {
    public T data;
    public MyCircularLinkedListNode<T> next;

    public MyCircularLinkedListNode(T data) {
        this.data = data;
        this.next = null;
    }
}