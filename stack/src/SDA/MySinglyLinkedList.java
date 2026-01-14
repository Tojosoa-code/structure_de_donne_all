package SDA;

public class MySinglyLinkedList<T> {
    private MySinglyLinkedListNode<T> head;

    public MySinglyLinkedList() {
        this.head = null;
    }

    public void addFirst(T data) {
        MySinglyLinkedListNode<T> newNode = new MySinglyLinkedListNode<T>(data);
        newNode.next = head;
        this.head = newNode;
    }

    public void addLast(T data) {
        MySinglyLinkedListNode<T> newNode = new MySinglyLinkedListNode<T>(data);
        if (this.head == null) {
            this.head = newNode;
            return;
        }
        MySinglyLinkedListNode<T> current = this.head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void addAt(int index, T data) {
        if (index < 0) throw new IndexOutOfBoundsException("Index invalide");
        if (index == 0) {
            addFirst(data);
            return;
        }
        MySinglyLinkedListNode<T> current = this.head;
        for (int i = 0; current != null && i < index - 1; i++) {
            current = current.next;
        }
        if (current == null) throw new IndexOutOfBoundsException("Index trop grand");

        MySinglyLinkedListNode<T> newNode = new MySinglyLinkedListNode<T>(data);
        newNode.next = current.next;
        current.next = newNode;
    }

    public void removeFirst() {
        if (this.head == null) return;
        this.head = this.head.next;
    }

    public void removeLast() {
        if (this.head == null) return;
        if (this.head.next == null) {
            this.head = null;
            return;
        }
        MySinglyLinkedListNode<T> current = this.head;
        while (current.next.next != null) {
            current = current.next;
        }
        current.next = null;
    }

    public void removeAt(int index) {
        if (index < 0 || this.head == null) throw new IndexOutOfBoundsException("Index invalide");
        if (index == 0) {
            removeFirst();
            return;
        }
        MySinglyLinkedListNode<T> current = this.head;
        for (int i = 0; current.next != null && i < index - 1; i++) {
            current = current.next;
        }
        if (current.next == null) throw new IndexOutOfBoundsException("Index invalide");
        current.next = current.next.next;
    }

    public void removeValue(T value) {
        if (this.head == null) return;
        if (this.head.data == value) {
            this.head = this.head.next;
            return;
        }
        MySinglyLinkedListNode<T> current = this.head;
        while (current.next != null) {
            if (current.next.data == value) {
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }

    public boolean contains(T data) {
        MySinglyLinkedListNode<T> current = this.head;
        while (current != null) {
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    public int size() {
        int count = 0;
        MySinglyLinkedListNode<T> current = this.head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    public T get(int index) {
        if (index < 0) throw new IndexOutOfBoundsException("Index invalide");
        MySinglyLinkedListNode<T> current = this.head;
        for (int i = 0; current != null && i < index; i++) {
            current = current.next;
        }
        if (current == null) throw new IndexOutOfBoundsException("Index invalide");
        return current.data;
    }

    public void printList() {
        if (isEmpty()) {
            System.out.println("Liste vide");
            return;
        }
        MySinglyLinkedListNode<T> current = this.head;
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }

    public void clear() {
        this.head = null;
    }

    public void reverse() {
        MySinglyLinkedListNode<T> prev = null;
        MySinglyLinkedListNode<T> current = this.head;
        MySinglyLinkedListNode<T> next;
        while (current != null) {
            next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        this.head = prev;
    }

    public boolean isEmpty() {
        return this.head == null;
    }

    public MySinglyLinkedListNode<T> getHead() {
        return this.head;
    }
}
