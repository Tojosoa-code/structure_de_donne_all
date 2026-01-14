package AB;

import CH.MyDoublyLinkedList;
import SDA.MyQueue;

public class MyBinaryTree<T> {
    public MyBinaryTreeNode<T> root;

    public MyBinaryTree() {
        this.root = null;
    }

    public MyBinaryTreeNode<T> addRoot(T data) {
        if (this.root == null) {
            this.root = new MyBinaryTreeNode<T>(data);
        }
        return root;
    }

    public MyBinaryTreeNode<T> addLeft(MyBinaryTreeNode<T> parent, T data) {
        if (parent.left == null) {
            parent.left = new MyBinaryTreeNode<T>(data);
        }
        return parent.left;
    }

    public MyBinaryTreeNode<T> addRight(MyBinaryTreeNode<T> parent, T data) {
        if (parent.right == null) {
            parent.right = new MyBinaryTreeNode<T>(data);
        }
        return parent.right;
    }

    public MyBinaryTreeNode<T> getRoot() {
        return this.root;
    }

    public void traversePreOrder(MyBinaryTreeNode<T> node) {
        if (node == null) return;
        System.out.print(node.data + " ");
        traversePreOrder(node.left);
        traversePreOrder(node.right);
    }

    public void traverseInOrder(MyBinaryTreeNode<T> node) {
        if (node == null) return;
        traverseInOrder(node.left);
        System.out.print(node.data + " ");
        traverseInOrder(node.right);
    }

    public void traversePostOrder(MyBinaryTreeNode<T> node) {
        if (node == null) return;
        traversePostOrder(node.left);
        traversePostOrder(node.right);
        System.out.print(node.data + " ");
    }

    public void traverseLevelOrder() {
        if (this.root == null) return;
        MyQueue<MyBinaryTreeNode<T>> queue = new MyQueue<MyBinaryTreeNode<T>>();
        queue.enqueue(this.root);
        while (!queue.isEmpty()) {
            MyBinaryTreeNode<T> current = queue.dequeue();
            System.out.print(current.data + " ");
            if (current.left != null) queue.enqueue(current.left);
            if (current.right != null) queue.enqueue(current.right);
        }
    }

    public boolean contains(MyBinaryTreeNode<T> node, T value) {
        if (node == null) return false;
        if (node.data.equals(value)) return true;
        return contains(node.left, value) || contains(node.right, value);
    }

    public int height(MyBinaryTreeNode<T> node) {
        if (node == null) return 0;
        int leftH = height(node.left);
        int rightH = height(node.right);
        return 1 + Math.max(leftH, rightH);
    }

    public int countNodes(MyBinaryTreeNode<T> node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public int countLeaves(MyBinaryTreeNode<T> node) {
        if (node == null) return 0;
        if (node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    public void clear() {
        this.root = null;
    }

    /**
     * 1. Vérifie si tous les niveaux de l'arbre sont bien remplis
     * Un arbre parfait a tous ses niveaux complètement remplis
     */
    public boolean isPerfect(MyBinaryTreeNode<T> node) {
        int h = height(node);
        int nodeCount = countNodes(node);
        // Un arbre parfait de hauteur h a exactement (2^h - 1) noeuds
        int expectedNodes = (int) Math.pow(2, h) - 1;
        return nodeCount == expectedNodes;
    }

    /**
     * 2. Inverse l'arbre (effet miroir)
     * Échange récursivement les sous-arbres gauche et droit
     */
    public void mirror(MyBinaryTreeNode<T> node) {
        if (node == null) return;

        // Échanger les enfants gauche et droit
        MyBinaryTreeNode<T> temp = node.left;
        node.left = node.right;
        node.right = temp;

        // Appliquer récursivement sur les sous-arbres
        mirror(node.left);
        mirror(node.right);
    }

    /**
     * 3. Supprime toutes les feuilles de l'arbre
     */
    public void removeLeaves(MyBinaryTreeNode<T> node) {
        if (node == null) return;

        // Si les deux enfants sont des feuilles, les supprimer
        if (node.left != null && node.left.left == null && node.left.right == null) {
            node.left = null;
        }
        if (node.right != null && node.right.left == null && node.right.right == null) {
            node.right = null;
        }

        // Continuer récursivement
        removeLeaves(node.left);
        removeLeaves(node.right);
    }

    /**
     * 4. Parcours en zigzag (niveau 1: gauche à droite, niveau 2: droite à gauche, etc.)
     */
    public void traverseZigzag() {
        if (this.root == null) return;

        MyQueue<MyBinaryTreeNode<T>> queue = new MyQueue<>();
        queue.enqueue(this.root);
        boolean leftToRight = true;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            T[] levelNodes = (T[]) new Object[levelSize];

            // Traiter tous les noeuds du niveau actuel
            for (int i = 0; i < levelSize; i++) {
                MyBinaryTreeNode<T> current = queue.dequeue();

                // Placer le noeud selon la direction
                int index = leftToRight ? i : (levelSize - 1 - i);
                levelNodes[index] = current.data;

                // Ajouter les enfants à la queue
                if (current.left != null) queue.enqueue(current.left);
                if (current.right != null) queue.enqueue(current.right);
            }

            // Afficher le niveau
            for (T data : levelNodes) {
                System.out.print(data + " ");
            }

            // Inverser la direction pour le niveau suivant
            leftToRight = !leftToRight;
        }
        System.out.println();
    }

    /**
     * 5. Vérifie l'égalité stricte de deux arbres (structure et données identiques)
     */
    public boolean isIdentical(MyBinaryTreeNode<T> node1, MyBinaryTreeNode<T> node2) {
        // Les deux noeuds sont null
        if (node1 == null && node2 == null) return true;

        // Un seul est null
        if (node1 == null || node2 == null) return false;

        // Vérifier les données et récursivement les sous-arbres
        return node1.data.equals(node2.data) &&
                isIdentical(node1.left, node2.left) &&
                isIdentical(node1.right, node2.right);
    }

    /**
     * 6. Convertit l'arbre binaire en liste doublement chaînée (parcours infixe)
     * La liste résultante contient les éléments dans l'ordre infixe
     */
    public MyDoublyLinkedList<T> toDoublyLinkedList() {
        MyDoublyLinkedList<T> list = new MyDoublyLinkedList<>();
        inOrderToList(this.root, list);
        return list;
    }

    /**
     * Méthode auxiliaire pour toDoublyLinkedList
     * Parcourt l'arbre en ordre infixe et ajoute les éléments à la liste
     */
    private void inOrderToList(MyBinaryTreeNode<T> node, MyDoublyLinkedList<T> list) {
        if (node == null) return;

        inOrderToList(node.left, list);
        list.addLast(node.data);
        inOrderToList(node.right, list);
    }

    /**
     * Méthode utilitaire pour obtenir la taille de la queue (si non existante)
     */
    private int getQueueSize(MyQueue<MyBinaryTreeNode<T>> queue) {
        int size = 0;
        MyQueue<MyBinaryTreeNode<T>> tempQueue = new MyQueue<>();

        while (!queue.isEmpty()) {
            MyBinaryTreeNode<T> node = queue.dequeue();
            tempQueue.enqueue(node);
            size++;
        }

        while (!tempQueue.isEmpty()) {
            queue.enqueue(tempQueue.dequeue());
        }

        return size;
    }
}