package SDA;

public class MyStack<T> {
    private MyStackNode<T> top;
    private int size;

    public MyStack() {
        this.top = null;
        this.size = 0;
    }

    public void push(T data) {
        MyStackNode<T> newNode = new MyStackNode<T>(data);
        newNode.next = this.top;
        this.top = newNode;
        this.size++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new RuntimeException("Pile vide. Impossible de dépiler.");
        }
        T value = this.top.data;
        this.top = this.top.next;
        this.size--;
        return value;
    }

    public T peek() {
        if (isEmpty()) {
            throw new RuntimeException("Pile vide. Aucun élément à consulter.");
        }
        return this.top.data;
    }

    public boolean isEmpty() {
        return this.top == null;
    }

    public int size() {
        return this.size;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Pile vide.");
            return;
        }
        MyStackNode<T> current = this.top;
        System.out.println("Contenu de la pile (du sommet vers la base) :");
        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }
        System.out.println();
    }
}