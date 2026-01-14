import SEARCH.MyBinarySearchTree;
import AB.MyBinaryTreeNode;

public class TestBinarySearchTree {
    public static void main(String[] args) {
        System.out.println("=== Insertion inversée ===");

        MyBinarySearchTree<Integer> tree = new MyBinarySearchTree<>();

        // Tableau de valeurs à insérer
        Integer[] values = {8, 3, 10, 1, 6, 20, 9, 5};

        // Test d'insertion
        System.out.println("1. Insertion de " + java.util.Arrays.toString(values) + " avec insertion inversée :");

        // Insérer toutes les valeurs
        for (int value : values) {
            System.out.println("   Insertion de " + value + ":");
            tree.insert(value);

            // Afficher l'arbre après chaque insertion
            System.out.print("   Parcours in-ordre: ");
            tree.traverseInOrder(tree.root);
            System.out.println();

            // Afficher la structure visuelle
            System.out.println("   Structure actuelle:");
            displayTree(tree.root);
            System.out.println();
        }

        displayTree(tree.root);
    }

    // Méthode pour afficher l'arbre de manière visuelle
    private static void displayTree(MyBinaryTreeNode<Integer> root) {
        if (root == null) {
            System.out.println("   (arbre vide)");
            return;
        }

        // Utiliser un parcours par niveau pour afficher l'arbre
        java.util.Queue<MyBinaryTreeNode<Integer>> queue =
                new java.util.LinkedList<>();
        queue.add(root);
        int level = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size();
            System.out.print("   Niveau " + level + ": ");

            for (int i = 0; i < levelSize; i++) {
                MyBinaryTreeNode<Integer> current = queue.poll();

                if (current != null) {
                    System.out.print(current.data + " ");

                    // Ajouter les enfants même s'ils sont null pour voir la structure
                    queue.add(current.left);
                    queue.add(current.right);
                } else {
                    System.out.print("null ");
                    queue.add(null);  // Placeholders pour les enfants null
                    queue.add(null);
                }
            }
            System.out.println();
            level++;

            // Arrêter si tous les éléments du niveau suivant sont null
            boolean allNull = true;
            for (MyBinaryTreeNode<Integer> node : queue) {
                if (node != null) {
                    allNull = false;
                    break;
                }
            }
            if (allNull) break;
        }
    }
}