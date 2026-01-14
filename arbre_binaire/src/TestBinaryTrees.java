import CH.MyDoublyLinkedList;
import AB.MyBinaryTree;
import AB.MyBinaryTreeNode;
import SEARCH.MyBinarySearchTree;
import COMPLETE.MyCompleteBinaryTree;

/**
 * Classe de test complète pour tous les exercices sur les arbres binaires
 */
public class TestBinaryTrees {

    public static void main(String[] args) {
        testPartie1();
        System.out.println("\n" + "=".repeat(70) + "\n");
        testBinarySearchTree();
        System.out.println("\n" + "=".repeat(70) + "\n");
        testCompleteBinaryTree();
    }

    /**
     * Test de la Partie 1 - Méthodes de base
     */
    public static void testPartie1() {
        System.out.println("===== TEST PARTIE 1 - MÉTHODES DE BASE =====\n");

        // Créer un arbre binaire
        MyBinaryTree<Integer> tree = new MyBinaryTree<>();
        MyBinaryTreeNode<Integer> root = tree.addRoot(10);
        MyBinaryTreeNode<Integer> left = tree.addLeft(root, 5);
        MyBinaryTreeNode<Integer> right = tree.addRight(root, 15);
        tree.addLeft(left, 3);
        tree.addRight(left, 7);
        tree.addLeft(right, 12);
        tree.addRight(right, 20);

        System.out.println("Arbre créé:");
        System.out.println("        10");
        System.out.println("       /  \\");
        System.out.println("      5    15");
        System.out.println("     / \\   / \\");
        System.out.println("    3   7 12  20");
        System.out.println();

        // Test 1: isPerfect
        System.out.println("--- Test isPerfect() ---");
        System.out.println("L'arbre est parfait ? " + tree.isPerfect(tree.getRoot()));
        System.out.println();

        // Test 2: traverseZigzag
        System.out.println("--- Test traverseZigzag() ---");
        System.out.print("Parcours zigzag: ");
        tree.traverseZigzag();
        System.out.println();

        // Test 3: mirror
        System.out.println("--- Test mirror() ---");
        System.out.print("Parcours infixe avant mirror: ");
        tree.traverseInOrder(tree.getRoot());
        System.out.println();
        tree.mirror(tree.getRoot());
        System.out.print("Parcours infixe après mirror: ");
        tree.traverseInOrder(tree.getRoot());
        System.out.println();
        tree.mirror(tree.getRoot()); // Remettre dans l'ordre original
        System.out.println();

        // Test 4: isIdentical
        System.out.println("--- Test isIdentical() ---");
        MyBinaryTree<Integer> tree2 = new MyBinaryTree<>();
        MyBinaryTreeNode<Integer> root2 = tree2.addRoot(10);
        MyBinaryTreeNode<Integer> left2 = tree2.addLeft(root2, 5);
        MyBinaryTreeNode<Integer> right2 = tree2.addRight(root2, 15);
        tree2.addLeft(left2, 3);
        tree2.addRight(left2, 7);
        tree2.addLeft(right2, 12);
        tree2.addRight(right2, 20);

        System.out.println("Les deux arbres sont identiques ? " +
                tree.isIdentical(tree.getRoot(), tree2.getRoot()));

        tree2.addLeft(left2, 99); // Modifier le second arbre
        System.out.println("Après modification, identiques ? " +
                tree.isIdentical(tree.getRoot(), tree2.getRoot()));
        System.out.println();

        // Test 5: toDoublyLinkedList
        System.out.println("--- Test toDoublyLinkedList() ---");
        MyDoublyLinkedList<Integer> list = tree.toDoublyLinkedList();
        System.out.print("Liste doublement chaînée (ordre infixe): ");
        // Afficher la liste manuellement si printList() n'existe pas
        if (list.size() > 0) {
            for (int i = 0; i < list.size(); i++) {
                System.out.print(list.get(i) + " ");
            }
        }
        System.out.println();
        System.out.println();

        // Test 6: removeLeaves
        System.out.println("--- Test removeLeaves() ---");
        System.out.println("Nombre de feuilles avant: " + tree.countLeaves(tree.getRoot()));
        System.out.print("Parcours niveau avant: ");
        tree.traverseLevelOrder();
        System.out.println();
        tree.removeLeaves(tree.getRoot());
        System.out.println("Nombre de feuilles après: " + tree.countLeaves(tree.getRoot()));
        System.out.print("Parcours niveau après: ");
        tree.traverseLevelOrder();
        System.out.println();
    }

    /**
     * Test de la Partie 2.1 - Arbre Binaire de Recherche
     */
    public static void testBinarySearchTree() {
        System.out.println("===== TEST PARTIE 2.1 - ARBRE BINAIRE DE RECHERCHE =====\n");

        MyBinarySearchTree<Integer> bst = new MyBinarySearchTree<>();

        // Insertion
        System.out.println("--- Test insert() ---");
        int[] values = {50, 30, 70, 20, 40, 60, 80, 10, 25, 35, 65};
        System.out.print("Insertion des valeurs: ");
        for (int val : values) {
            System.out.print(val + " ");
            bst.insert(val);
        }
        System.out.println("\n");

        // Test des doublons
        System.out.println("Tentative d'insertion d'un doublon (50)...");
        bst.insert(50);
        System.out.println("Nombre de noeuds: " + bst.countNodes(bst.getRoot()) +
                " (devrait être " + values.length + ")");
        System.out.println();

        // Parcours
        System.out.println("--- Parcours de l'arbre ---");
        System.out.print("Parcours infixe (ordre croissant): ");
        bst.traverseInOrder(bst.getRoot());
        System.out.println();
        System.out.print("Parcours préfixe: ");
        bst.traversePreOrder(bst.getRoot());
        System.out.println();
        System.out.print("Parcours postfixe: ");
        bst.traversePostOrder(bst.getRoot());
        System.out.println("\n");

        // Recherche
        System.out.println("--- Test search() ---");
        System.out.println("Recherche 40: " + bst.search(40));
        System.out.println("Recherche 35: " + bst.search(35));
        System.out.println("Recherche 100: " + bst.search(100));
        System.out.println();

        // Min et Max
        System.out.println("--- Test findMin() et findMax() ---");
        System.out.println("Valeur minimale: " + bst.findMin());
        System.out.println("Valeur maximale: " + bst.findMax());
        System.out.println();

        // Vérification BST
        System.out.println("--- Test isBST() ---");
        System.out.println("Est un arbre binaire de recherche valide ? " + bst.isBST());
        System.out.println();

        // Suppression
        System.out.println("--- Test delete() ---");
        System.out.println("Suppression de 20 (noeud avec un enfant)...");
        bst.delete(20);
        System.out.print("Parcours infixe: ");
        bst.traverseInOrder(bst.getRoot());
        System.out.println();

        System.out.println("Suppression de 30 (noeud avec deux enfants)...");
        bst.delete(30);
        System.out.print("Parcours infixe: ");
        bst.traverseInOrder(bst.getRoot());
        System.out.println();

        System.out.println("Suppression de 65 (feuille)...");
        bst.delete(65);
        System.out.print("Parcours infixe: ");
        bst.traverseInOrder(bst.getRoot());
        System.out.println("\n");

        System.out.println("Hauteur de l'arbre: " + bst.height(bst.getRoot()));
        System.out.println("Nombre de noeuds: " + bst.countNodes(bst.getRoot()));
    }

    /**
     * Test de la Partie 2.2 - Arbre Binaire Complet
     */
    public static void testCompleteBinaryTree() {
        System.out.println("===== TEST PARTIE 2.2 - ARBRE BINAIRE COMPLET =====\n");

        MyCompleteBinaryTree<Integer> cbt = new MyCompleteBinaryTree<>();

        // Insertion
        System.out.println("--- Test insert() ---");
        System.out.println("Insertion de 1 à 10...");
        for (int i = 1; i <= 10; i++) {
            cbt.insert(i);
        }
        System.out.println();

        // Affichage niveau par niveau
        System.out.println("--- Structure de l'arbre ---");
        cbt.displayLevelByLevel();
        System.out.println();

        // Vérification de complétude
        System.out.println("--- Test isComplete() ---");
        System.out.println("L'arbre est complet ? " + cbt.isComplete());
        System.out.println();

        // Parcours
        System.out.println("--- Parcours de l'arbre ---");
        System.out.print("Parcours niveau: ");
        cbt.traverseLevelOrder();
        System.out.println();
        System.out.print("Parcours infixe: ");
        cbt.traverseInOrder(cbt.getRoot());
        System.out.println("\n");

        // Propriétés
        System.out.println("--- Propriétés de l'arbre ---");
        System.out.println("Taille: " + cbt.size());
        System.out.println("Hauteur: " + cbt.height(cbt.getRoot()));
        System.out.println("Nombre de feuilles: " + cbt.countLeaves(cbt.getRoot()));
        System.out.println("Est parfait ? " + cbt.isPerfect(cbt.getRoot()));
        System.out.println();

        // Suppression
        System.out.println("--- Test delete() ---");
        System.out.println("Suppression de l'élément 5...");
        cbt.delete(5);
        cbt.displayLevelByLevel();
        System.out.println("Est toujours complet ? " + cbt.isComplete());
        System.out.println();

        System.out.println("Suppression du dernier élément...");
        cbt.deleteLast();
        cbt.displayLevelByLevel();
        System.out.println("Est toujours complet ? " + cbt.isComplete());
        System.out.println();

        // Insertion après suppression
        System.out.println("--- Insertion après suppression ---");
        cbt.insert(99);
        cbt.insert(88);
        cbt.displayLevelByLevel();
        System.out.println("Est toujours complet ? " + cbt.isComplete());
    }
}
