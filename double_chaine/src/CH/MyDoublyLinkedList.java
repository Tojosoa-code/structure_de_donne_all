package CH;

public class MyDoublyLinkedList<T> {
    private MyDoublyLinkedListNode<T> head;
    private MyDoublyLinkedListNode<T> tail;
    private int size;

    public MyDoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.size = 0;
    }

    public void addFirst(T data) {
        MyDoublyLinkedListNode<T> newNode = new MyDoublyLinkedListNode<>(data);
        if (this.head == null) {
            this.head = this.tail = newNode;
        } else {
            newNode.next = this.head;
            this.head.prev = newNode;
            this.head = newNode;
        }
        this.size++;
    }

    public void addLast(T data) {
        MyDoublyLinkedListNode<T> newNode = new MyDoublyLinkedListNode<>(data);
        if (this.tail == null) {
            this.head = this.tail = newNode;
        } else {
            this.tail.next = newNode;
            newNode.prev = this.tail;
            this.tail = newNode;
        }
        this.size++;
    }

    public T removeFirst() {
        if (head == null) throw new RuntimeException("Liste vide !");
        T data = this.head.data;
        if (this.head == this.tail) {
            this.head = this.tail = null;
        } else {
            this.head = this.head.next;
            this.head.prev = null;
        }
        this.size--;
        return data;
    }

    public T removeLast() {
        if (this.tail == null) throw new RuntimeException("Liste vide !");
        T data = this.tail.data;
        if (this.head == this.tail) {
            this.head = this.tail = null;
        } else {
            this.tail = this.tail.prev;
            this.tail.next = null;
        }
        this.size--;
        return data;
    }

    public boolean removeValue(T value) {
        MyDoublyLinkedListNode<T> current = this.head;
        while (current != null) {
            if (current.data.equals(value)) {
                if (current.equals(this.head)) {
                    removeFirst();
                } else if (current.equals(this.tail)) {
                    removeLast();
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;
                    this.size--;
                }
                return true;
            }
            current = current.next;
        }
        return false;
    }

    public boolean contains(T value) {
        MyDoublyLinkedListNode<T> current = this.head;
        while (current != null) {
            if (current.data == value) return true;
            current = current.next;
        }
        return false;
    }

    public int size() {
        return this.size;
    }

    public boolean isEmpty() {
        return this.size == 0;
    }

    public void displayForward() {
        MyDoublyLinkedListNode<T> current = this.head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public void displayBackward() {
        MyDoublyLinkedListNode<T> current = this.tail;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.prev;
        }
        System.out.println("null");
    }

    public T get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
        MyDoublyLinkedListNode<T> current;
        if (index < size / 2) {
            current = this.head;
            for (int i = 0; i < index; i++) current = current.next;
        } else {
            current = this.tail;
            for (int i = size - 1; i > index; i--) current = current.prev;
        }
        return current.data;
    }

    // 1. insertAt - insère un élément à une position donnée
    public void insertAt(int index, T value) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index invalide: " + index);
        }

        if (index == 0) {
            addFirst(value);
            return;
        }

        if (index == size) {
            addLast(value);
            return;
        }

        MyDoublyLinkedListNode<T> newNode = new MyDoublyLinkedListNode<>(value);
        MyDoublyLinkedListNode<T> current = head;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        newNode.prev = current.prev;
        newNode.next = current;
        current.prev.next = newNode;
        current.prev = newNode;
        size++;
    }

    // 2. set - modifie la donnée à une position
    public void set(int index, T value) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index invalide: " + index);
        }

        MyDoublyLinkedListNode<T> current;
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }

        current.data = value;
    }

    // 3. indexOf - retourne la première position où la valeur apparaît
    public int indexOf(T value) {
        MyDoublyLinkedListNode<T> current = head;
        int index = 0;

        while (current != null) {
            if (current.data.equals(value)) {
                return index;
            }
            current = current.next;
            index++;
        }

        return -1; // valeur non trouvée
    }

    // 4. lastIndexOf - retourne la dernière position où la valeur apparaît
    public int lastIndexOf(T value) {
        MyDoublyLinkedListNode<T> current = tail;
        int index = size - 1;

        while (current != null) {
            if (current.data.equals(value)) {
                return index;
            }
            current = current.prev;
            index--;
        }

        return -1; // valeur non trouvée
    }

    // 5. reverse - inverse totalement la liste
    public void reverse() {
        if (head == null || head == tail) {
            return; // liste vide ou avec un seul élément
        }

        MyDoublyLinkedListNode<T> current = head;
        MyDoublyLinkedListNode<T> temp = null;

        // Inverser les liens prev et next pour chaque nœud
        while (current != null) {
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev; // avancer (dans la direction inversée)
        }

        // Échanger head et tail
        temp = head;
        head = tail;
        tail = temp;
    }

    // 6. clone - retourne une copie de la liste
    public MyDoublyLinkedList<T> clone() {
        MyDoublyLinkedList<T> newList = new MyDoublyLinkedList<>();
        MyDoublyLinkedListNode<T> current = head;

        while (current != null) {
            newList.addLast(current.data);
            current = current.next;
        }

        return newList;
    }

    // 7. removeAt - supprime l'élément à l'index donné
    public void removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index invalide: " + index);
        }

        if (index == 0) {
            removeFirst();
            return;
        }

        if (index == size - 1) {
            removeLast();
            return;
        }

        MyDoublyLinkedListNode<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        current.prev.next = current.next;
        current.next.prev = current.prev;
        size--;
    }

    // 8. equals - vérifie si la liste est identique à une autre liste
    public boolean equals(MyDoublyLinkedList<T> autre) {
        if (autre == null) {
            return false;
        }

        if (this.size != autre.size) {
            return false;
        }

        MyDoublyLinkedListNode<T> current1 = this.head;
        MyDoublyLinkedListNode<T> current2 = autre.head;

        while (current1 != null) {
            if (!current1.data.equals(current2.data)) {
                return false;
            }
            current1 = current1.next;
            current2 = current2.next;
        }

        return true;
    }

    // Dans MyDoublyLinkedList.java

    // Obtenir le nœud head
    public MyDoublyLinkedListNode<T> getHead() {
        return this.head;
    }

    // Obtenir le nœud tail
    public MyDoublyLinkedListNode<T> getTail() {
        return this.tail;
    }

    // Obtenir un nœud à un index spécifique
    public MyDoublyLinkedListNode<T> getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index invalide: " + index);
        }

        MyDoublyLinkedListNode<T> current;

        if (index < size / 2) {
            current = this.head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = this.tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }

        return current;
    }
}
