package COMPLETE;

import AB.MyBinaryTree;
import AB.MyBinaryTreeNode;
import SDA.MyQueue;

public class MyCompleteBinaryTree<T> extends MyBinaryTree<T> {

    /**
     * Insère un élément en maintenant la propriété d'arbre complet
     * Les noeuds sont insérés niveau par niveau, de gauche à droite
     */
    public void insert(T data) {
        MyBinaryTreeNode<T> newNode = new MyBinaryTreeNode<>(data);

        // Si l'arbre est vide, créer la racine
        if (this.root == null) {
            this.root = newNode;
            return;
        }

        // Utiliser BFS pour trouver le premier noeud qui n'a pas deux enfants
        MyQueue<MyBinaryTreeNode<T>> queue = new MyQueue<>();
        queue.enqueue(this.root);

        while (!queue.isEmpty()) {
            MyBinaryTreeNode<T> current = queue.dequeue();

            // Si le noeud n'a pas d'enfant gauche, insérer là
            if (current.left == null) {
                current.left = newNode;
                return;
            } else {
                queue.enqueue(current.left);
            }

            // Si le noeud n'a pas d'enfant droit, insérer là
            if (current.right == null) {
                current.right = newNode;
                return;
            } else {
                queue.enqueue(current.right);
            }
        }
    }

    /**
     * Vérifie si l'arbre est complet
     * @return true si l'arbre est complet, false sinon
     */
    public boolean isComplete() {
        if (this.root == null) {
            return true;
        }

        MyQueue<MyBinaryTreeNode<T>> queue = new MyQueue<>();
        queue.enqueue(this.root);
        boolean flag = false; // Devient true quand on trouve un noeud incomplet

        while (!queue.isEmpty()) {
            MyBinaryTreeNode<T> current = queue.dequeue();

            // Vérifier l'enfant gauche
            if (current.left != null) {
                // Si on a déjà trouvé un noeud incomplet, l'arbre n'est pas complet
                if (flag) {
                    return false;
                }
                queue.enqueue(current.left);
            } else {
                // Noeud sans enfant gauche, marquer comme incomplet
                flag = true;
            }

            // Vérifier l'enfant droit
            if (current.right != null) {
                // Si on a déjà trouvé un noeud incomplet, l'arbre n'est pas complet
                if (flag) {
                    return false;
                }
                queue.enqueue(current.right);
            } else {
                // Noeud sans enfant droit, marquer comme incomplet
                flag = true;
            }
        }

        return true;
    }

    /**
     * Supprime le dernier noeud de l'arbre (maintient la propriété complète)
     */
    public void deleteLast() {
        if (this.root == null) {
            return;
        }

        // Si l'arbre n'a qu'un seul noeud
        if (this.root.left == null && this.root.right == null) {
            this.root = null;
            return;
        }

        // Trouver le dernier noeud et son parent
        MyQueue<MyBinaryTreeNode<T>> queue = new MyQueue<>();
        queue.enqueue(this.root);
        MyBinaryTreeNode<T> current = null;
        MyBinaryTreeNode<T> parent = null;

        while (!queue.isEmpty()) {
            parent = current;
            current = queue.dequeue();

            if (current.left != null) {
                queue.enqueue(current.left);
            }
            if (current.right != null) {
                queue.enqueue(current.right);
            }
        }

        // Supprimer le dernier noeud
        if (parent.right == current) {
            parent.right = null;
        } else if (parent.left == current) {
            parent.left = null;
        }
    }

    /**
     * Supprime un élément spécifique tout en maintenant la structure complète
     * Remplace l'élément par le dernier noeud puis supprime le dernier
     */
    public void delete(T data) {
        if (this.root == null) {
            return;
        }

        // Trouver le noeud à supprimer et le dernier noeud
        MyQueue<MyBinaryTreeNode<T>> queue = new MyQueue<>();
        queue.enqueue(this.root);
        MyBinaryTreeNode<T> nodeToDelete = null;
        MyBinaryTreeNode<T> lastNode = null;

        while (!queue.isEmpty()) {
            lastNode = queue.dequeue();

            if (lastNode.data.equals(data)) {
                nodeToDelete = lastNode;
            }

            if (lastNode.left != null) {
                queue.enqueue(lastNode.left);
            }
            if (lastNode.right != null) {
                queue.enqueue(lastNode.right);
            }
        }

        // Si le noeud n'existe pas
        if (nodeToDelete == null) {
            return;
        }

        // Remplacer la donnée du noeud à supprimer par celle du dernier noeud
        T lastData = lastNode.data;
        deleteLast();
        nodeToDelete.data = lastData;
    }

    /**
     * Retourne le nombre de noeuds dans l'arbre
     */
    public int size() {
        return countNodes(this.root);
    }

    /**
     * Affiche l'arbre niveau par niveau pour visualiser la structure complète
     */
    public void displayLevelByLevel() {
        if (this.root == null) {
            System.out.println("Arbre vide");
            return;
        }

        MyQueue<MyBinaryTreeNode<T>> queue = new MyQueue<>();
        queue.enqueue(this.root);
        int level = 1;

        while (!queue.isEmpty()) {
            int levelSize = countQueueSize(queue);
            System.out.print("Niveau " + level + ": ");

            for (int i = 0; i < levelSize; i++) {
                MyBinaryTreeNode<T> current = queue.dequeue();
                System.out.print(current.data + " ");

                if (current.left != null) {
                    queue.enqueue(current.left);
                }
                if (current.right != null) {
                    queue.enqueue(current.right);
                }
            }
            System.out.println();
            level++;
        }
    }

    /**
     * Méthode auxiliaire pour compter les éléments dans la queue
     */
    private int countQueueSize(MyQueue<MyBinaryTreeNode<T>> queue) {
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

    // Redéfinir les méthodes héritées pour maintenir la propriété complète
    @Override
    public MyBinaryTreeNode<T> addRoot(T data) {
        insert(data);
        return this.root;
    }

    @Override
    public MyBinaryTreeNode<T> addLeft(MyBinaryTreeNode<T> parent, T data) {
        // Dans un arbre complet, on utilise insert() au lieu de cette méthode
        System.out.println("Utilisez insert() pour maintenir la propriété d'arbre complet");
        return null;
    }

    @Override
    public MyBinaryTreeNode<T> addRight(MyBinaryTreeNode<T> parent, T data) {
        // Dans un arbre complet, on utilise insert() au lieu de cette méthode
        System.out.println("Utilisez insert() pour maintenir la propriété d'arbre complet");
        return null;
    }
}