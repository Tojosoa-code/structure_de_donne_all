package LC;

import CH.MyDoublyLinkedList; // Assure-toi que cette classe accepte aussi les objets ou adapte-la

public class MyCircularLinkedList<T> {
    private MyCircularLinkedListNode<T> tail;

    public MyCircularLinkedList() {
        this.tail = null;
    }

    public boolean isEmpty() {
        return this.tail == null;
    }

    public void add(T data) {
        MyCircularLinkedListNode<T> newNode = new MyCircularLinkedListNode<>(data);
        if (isEmpty()) {
            this.tail = newNode;
            this.tail.next = this.tail;
        } else {
            newNode.next = this.tail.next;
            this.tail.next = newNode;
            this.tail = newNode;
        }
    }

    public void addFirst(T data) {
        MyCircularLinkedListNode<T> newNode = new MyCircularLinkedListNode<>(data);
        if (isEmpty()) {
            this.tail = newNode;
            this.tail.next = this.tail;
        } else {
            newNode.next = this.tail.next;
            this.tail.next = newNode;
        }
    }

    public boolean remove(T data) {
        if (isEmpty()) return false;
        MyCircularLinkedListNode<T> current = this.tail.next;
        MyCircularLinkedListNode<T> prev = this.tail;
        do {
            // Utilisation de .equals() pour comparer les noms (Strings)
            if (current.data.equals(data)) {
                if (current == this.tail && current.next == this.tail) {
                    this.tail = null;
                } else {
                    prev.next = current.next;
                    if (current == this.tail) this.tail = prev;
                }
                return true;
            }
            prev = current;
            current = current.next;
        } while (current != this.tail.next);
        return false;
    }

    public int size() {
        if (isEmpty()) return 0;
        int count = 0;
        MyCircularLinkedListNode<T> current = this.tail.next;
        do {
            count++;
            current = current.next;
        } while (current != this.tail.next);
        return count;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Liste vide");
            return;
        }
        MyCircularLinkedListNode<T> current = this.tail.next;
        do {
            System.out.print(current.data + " -> ");
            current = current.next;
        } while (current != this.tail.next);
        System.out.println("(cycle)");
    }

    // ========== LES 10 MÉTHODES DE L'EXERCICE ==========

    public void addAt(int index, T data) {
        if (index < 0) throw new IndexOutOfBoundsException();
        if (index == 0) { addFirst(data); return; }
        MyCircularLinkedListNode<T> current = this.tail.next;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
            if (current == this.tail.next) throw new IndexOutOfBoundsException();
        }
        MyCircularLinkedListNode<T> newNode = new MyCircularLinkedListNode<>(data);
        newNode.next = current.next;
        current.next = newNode;
        if (current == this.tail) this.tail = newNode;
    }

    public T getAt(int index) {
        if (isEmpty() || index < 0) throw new IndexOutOfBoundsException();
        MyCircularLinkedListNode<T> current = this.tail.next;
        for (int i = 0; i < index; i++) {
            current = current.next;
            if (current == this.tail.next) throw new IndexOutOfBoundsException();
        }
        return current.data;
    }

    public void setAt(int index, T data) {
        if (isEmpty() || index < 0) throw new IndexOutOfBoundsException();
        MyCircularLinkedListNode<T> current = this.tail.next;
        for (int i = 0; i < index; i++) {
            current = current.next;
            if (current == this.tail.next) throw new IndexOutOfBoundsException();
        }
        current.data = data;
    }

    public int indexOf(T data) {
        if (isEmpty()) return -1;
        MyCircularLinkedListNode<T> current = this.tail.next;
        int index = 0;
        do {
            if (current.data.equals(data)) return index;
            current = current.next;
            index++;
        } while (current != this.tail.next);
        return -1;
    }

    public boolean removeAt(int index) {
        if (isEmpty() || index < 0) return false;
        if (index == 0) {
            if (this.tail.next == this.tail) this.tail = null;
            else this.tail.next = this.tail.next.next;
            return true;
        }
        MyCircularLinkedListNode<T> current = this.tail.next;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
            if (current.next == this.tail.next) return false;
        }
        if (current.next == this.tail) this.tail = current;
        current.next = current.next.next;
        return true;
    }

    public T getFirst() {
        if (isEmpty()) throw new IllegalStateException();
        return this.tail.next.data;
    }

    public T getLast() {
        if (isEmpty()) throw new IllegalStateException();
        return this.tail.data;
    }

    public void merge(MyCircularLinkedList<T> other) {
        if (other == null || other.isEmpty()) return;
        if (this.isEmpty()) { this.tail = other.tail; return; }
        MyCircularLinkedListNode<T> thisHead = this.tail.next;
        this.tail.next = other.tail.next;
        other.tail.next = thisHead;
        this.tail = other.tail;
    }

    public void rotate(int k) {
        if (isEmpty() || size() <= 1) return;
        int s = size();
        k = k % s;
        if (k < 0) k = s + k;
        for (int i = 0; i < k; i++) {
            this.tail = this.tail.next;
        }
    }
}