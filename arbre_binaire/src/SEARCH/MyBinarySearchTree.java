package SEARCH;

import AB.MyBinaryTree;
import AB.MyBinaryTreeNode;

public class MyBinarySearchTree<T extends Comparable<T>> extends MyBinaryTree<T> {

    public void insert(T data) {
        this.root = insertRecursive(this.root, data);
    }

    private MyBinaryTreeNode<T> insertRecursive(MyBinaryTreeNode<T> node, T data) {
        if (node == null) {
            return new MyBinaryTreeNode<>(data);

        }

        int comparison = data.compareTo(node.data);

        if (comparison == 0) {
            return node;
        }

        else if (comparison < 0) {
            node.right = insertRecursive(node.right, data);
        }
        else {
            node.left = insertRecursive(node.left, data);
        }

        return node;
    }

    public boolean search(T data) {
        return searchRecursive(this.root, data);
    }


    private boolean searchRecursive(MyBinaryTreeNode<T> node, T data) {
        if (node == null) {
            return false;
        }

        int comparison = data.compareTo(node.data);

        if (comparison == 0) {
            return true;
        } else if (comparison < 0) {
            return searchRecursive(node.left, data);
        } else {
            return searchRecursive(node.right, data);
        }
    }

    /**
     * Trouve la valeur minimale dans l'arbre
     */
    public T findMin() {
        if (this.root == null) {
            return null;
        }
        return findMinRecursive(this.root).data;
    }

    /**
     * Méthode auxiliaire pour trouver le noeud avec la valeur minimale
     */
    private MyBinaryTreeNode<T> findMinRecursive(MyBinaryTreeNode<T> node) {
        if (node.left == null) {
            return node;
        }
        return findMinRecursive(node.left);
    }

    /**
     * Trouve la valeur maximale dans l'arbre
     */
    public T findMax() {
        if (this.root == null) {
            return null;
        }
        return findMaxRecursive(this.root).data;
    }

    /**
     * Méthode auxiliaire pour trouver le noeud avec la valeur maximale
     */
    private MyBinaryTreeNode<T> findMaxRecursive(MyBinaryTreeNode<T> node) {
        if (node.right == null) {
            return node;
        }
        return findMaxRecursive(node.right);
    }

    /**
     * Supprime un élément de l'arbre
     */
    public void delete(T data) {
        this.root = deleteRecursive(this.root, data);
    }

    /**
     * Méthode auxiliaire récursive pour la suppression
     */
    private MyBinaryTreeNode<T> deleteRecursive(MyBinaryTreeNode<T> node, T data) {
        if (node == null) {
            return null;
        }

        int comparison = data.compareTo(node.data);

        if (comparison < 0) {
            node.left = deleteRecursive(node.left, data);
        } else if (comparison > 0) {
            node.right = deleteRecursive(node.right, data);
        } else {
            // Noeud trouvé, trois cas:

            // Cas 1: Noeud sans enfant (feuille)
            if (node.left == null && node.right == null) {
                return null;
            }

            // Cas 2: Noeud avec un seul enfant
            if (node.left == null) {
                return node.right;
            }
            if (node.right == null) {
                return node.left;
            }

            // Cas 3: Noeud avec deux enfants
            // Trouver le successeur (plus petit élément du sous-arbre droit)
            MyBinaryTreeNode<T> successor = findMinRecursive(node.right);
            node.data = successor.data;
            node.right = deleteRecursive(node.right, successor.data);
        }

        return node;
    }

    /**
     * Vérifie si l'arbre respecte la propriété BST
     */
    public boolean isBST() {
        return isBSTRecursive(this.root, null, null);
    }

    /**
     * Méthode auxiliaire pour vérifier la propriété BST
     */
    private boolean isBSTRecursive(MyBinaryTreeNode<T> node, T min, T max) {
        if (node == null) {
            return true;
        }

        // Vérifier que le noeud est dans la plage [min, max]
        if (min != null && node.data.compareTo(min) <= 0) {
            return false;
        }
        if (max != null && node.data.compareTo(max) >= 0) {
            return false;
        }

        // Vérifier récursivement les sous-arbres
        return isBSTRecursive(node.left, min, node.data) &&
                isBSTRecursive(node.right, node.data, max);
    }

    // Les méthodes héritées peuvent être redéfinies si nécessaire
    @Override
    public MyBinaryTreeNode<T> addRoot(T data) {
        insert(data);
        return this.root;
    }
}