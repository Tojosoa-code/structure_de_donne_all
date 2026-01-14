package LISTE_DOUBLE_LINK_CIRCULAIRE;

public class MyDoublyCircularLinkedList<T> {

    private static class Node<T> {
        T data;
        Node<T> next;
        Node<T> prev;

        Node(T data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    private Node<T> head;
    private int size;

    public MyDoublyCircularLinkedList() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Vérifie si la liste est vide
     */
    public boolean isEmpty() {
        return this.head == null;
    }

    /**
     * Retourne la taille de la liste
     */
    public int size() {
        return this.size;
    }

    /**
     * Ajoute un élément au début de la liste
     */
    public void addFirst(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            this.head = newNode;
            newNode.next = newNode;
            newNode.prev = newNode;
        } else {
            Node<T> tail = this.head.prev;

            newNode.next = this.head;
            newNode.prev = tail;
            this.head.prev = newNode;
            tail.next = newNode;
            this.head = newNode;
        }
        this.size++;
    }

    /**
     * Ajoute un élément à la fin de la liste
     */
    public void addLast(T data) {
        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            this.head = newNode;
            newNode.next = newNode;
            newNode.prev = newNode;
        } else {
            Node<T> tail = this.head.prev;

            newNode.next = this.head;
            newNode.prev = tail;
            tail.next = newNode;
            this.head.prev = newNode;
        }
        this.size++;
    }

    /**
     * Insère un élément à l'indice spécifié
     */
    public void addAt(int index, T data) {
        if (index < 0 || index > this.size) {
            throw new IndexOutOfBoundsException("Index invalide : " + index);
        }

        if (index == 0) {
            addFirst(data);
            return;
        }

        if (index == this.size) {
            addLast(data);
            return;
        }

        Node<T> newNode = new Node<>(data);
        Node<T> current = this.head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        Node<T> prevNode = current.prev;
        newNode.next = current;
        newNode.prev = prevNode;
        prevNode.next = newNode;
        current.prev = newNode;

        this.size++;
    }

    /**
     * Récupère l'élément à l'indice spécifié
     */
    public T get(int index) {
        if (isEmpty() || index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("Index invalide : " + index);
        }

        Node<T> current = this.head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.data;
    }

    /**
     * Modifie l'élément à l'indice spécifié
     */
    public void set(int index, T data) {
        if (isEmpty() || index < 0 || index >= this.size) {
            throw new IndexOutOfBoundsException("Index invalide : " + index);
        }

        Node<T> current = this.head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        current.data = data;
    }

    /**
     * Récupère le premier élément
     */
    public T getFirst() {
        if (isEmpty()) {
            throw new IllegalStateException("Liste vide");
        }
        return this.head.data;
    }

    /**
     * Récupère le dernier élément
     */
    public T getLast() {
        if (isEmpty()) {
            throw new IllegalStateException("Liste vide");
        }
        return this.head.prev.data;
    }

    /**
     * Supprime le premier élément
     */
    public void removeFirst() {
        if (isEmpty()) return;

        if (this.size == 1) {
            this.head = null;
        } else {
            Node<T> tail = this.head.prev;
            this.head = this.head.next;
            this.head.prev = tail;
            tail.next = this.head;
        }
        this.size--;
    }

    /**
     * Supprime le dernier élément
     */
    public void removeLast() {
        if (isEmpty()) return;

        if (this.size == 1) {
            this.head = null;
        } else {
            Node<T> tail = this.head.prev;
            Node<T> newTail = tail.prev;
            newTail.next = this.head;
            this.head.prev = newTail;
        }
        this.size--;
    }

    /**
     * Supprime l'élément à l'indice spécifié
     */
    public boolean removeAt(int index) {
        if (isEmpty() || index < 0 || index >= this.size) {
            return false;
        }

        if (index == 0) {
            removeFirst();
            return true;
        }

        if (index == this.size - 1) {
            removeLast();
            return true;
        }

        Node<T> current = this.head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        current.prev.next = current.next;
        current.next.prev = current.prev;
        this.size--;
        return true;
    }

    /**
     * Supprime la première occurrence d'un élément
     */
    public boolean remove(T data) {
        if (isEmpty()) return false;

        Node<T> current = this.head;
        do {
            if (current.data.equals(data)) {
                if (this.size == 1) {
                    this.head = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                    if (current == this.head) {
                        this.head = current.next;
                    }
                }
                this.size--;
                return true;
            }
            current = current.next;
        } while (current != this.head);

        return false;
    }

    /**
     * Recherche l'indice de la première occurrence d'un élément
     */
    public int indexOf(T data) {
        if (isEmpty()) return -1;

        Node<T> current = this.head;
        int index = 0;

        do {
            if (current.data.equals(data)) {
                return index;
            }
            current = current.next;
            index++;
        } while (current != this.head);

        return -1;
    }

    /**
     * Vérifie si la liste contient un élément
     */
    public boolean contains(T data) {
        return indexOf(data) != -1;
    }

    /**
     * Rotation de k positions vers la droite (k > 0) ou gauche (k < 0)
     */
    public void rotate(int k) {
        if (isEmpty() || this.size == 1) return;

        k = k % this.size;
        if (k < 0) {
            k = this.size + k;
        }

        for (int i = 0; i < k; i++) {
            this.head = this.head.prev;
        }
    }

    /**
     * Inverse la liste (échange next et prev)
     */
    public void reverse() {
        if (isEmpty() || this.size == 1) return;

        Node<T> current = this.head;
        do {
            Node<T> temp = current.next;
            current.next = current.prev;
            current.prev = temp;
            current = current.prev; // Avancer (dans l'ancien sens)
        } while (current != this.head);

        this.head = this.head.next; // Ajuster head
    }

    /**
     * Affiche la liste dans le sens normal
     */
    public void display() {
        if (isEmpty()) {
            System.out.println("Liste vide");
            return;
        }

        Node<T> current = this.head;
        System.out.print("↻ ");
        do {
            System.out.print(current.data + " ⇄ ");
            current = current.next;
        } while (current != this.head);
        System.out.println("↻");
    }

    /**
     * Affiche la liste dans le sens inverse
     */
    public void displayReverse() {
        if (isEmpty()) {
            System.out.println("Liste vide");
            return;
        }

        Node<T> current = this.head.prev;
        System.out.print("↺ ");
        do {
            System.out.print(current.data + " ⇄ ");
            current = current.prev;
        } while (current != this.head.prev);
        System.out.println("↺");
    }

    /**
     * Vide la liste
     */
    public void clear() {
        this.head = null;
        this.size = 0;
    }
}