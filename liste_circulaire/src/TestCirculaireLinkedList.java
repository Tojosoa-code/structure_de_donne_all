/*

import LC.MyCircularLinkedList;

import LISTE_DOUBLE_LINK_CIRCULAIRE.MyDoublyCircularLinkedList;

public class TestCirculaireLinkedList {

    public static void main(String[] args) {
        testExercice1();
        System.out.println("\n" + "═".repeat(80) + "\n");
        testDoublyCircularList();
    }

    /**
     * Test de l'Exercice 1 - Méthodes de MyCircularLinkedList
     */
/*
    public static void testExercice1() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  TEST EXERCICE 1 - MyCircularLinkedList (méthodes)       ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        MyCircularLinkedList list = new MyCircularLinkedList();

        // Test 1: addAt
        System.out.println("--- Test addAt() ---");
        list.add(10);
        list.add(20);
        list.add(30);
        System.out.print("Liste initiale : ");
        list.display();

        list.addAt(1, 15);
        System.out.print("Après addAt(1, 15) : ");
        list.display();

        list.addAt(0, 5);
        System.out.print("Après addAt(0, 5) : ");
        list.display();
        System.out.println();

        // Test 2: getAt
        System.out.println("--- Test getAt() ---");
        System.out.println("getAt(0) : " + list.getAt(0));
        System.out.println("getAt(2) : " + list.getAt(2));
        System.out.println("getAt(4) : " + list.getAt(4));
        System.out.println();

        // Test 3: setAt
        System.out.println("--- Test setAt() ---");
        System.out.print("Avant setAt(2, 99) : ");
        list.display();
        list.setAt(2, 99);
        System.out.print("Après setAt(2, 99) : ");
        list.display();
        System.out.println();

        // Test 4: indexOf
        System.out.println("--- Test indexOf() ---");
        System.out.println("indexOf(99) : " + list.indexOf(99));
        System.out.println("indexOf(20) : " + list.indexOf(20));
        System.out.println("indexOf(999) : " + list.indexOf(999));
        System.out.println();

        // Test 5: removeAt
        System.out.println("--- Test removeAt() ---");
        System.out.print("Avant removeAt(2) : ");
        list.display();
        list.removeAt(2);
        System.out.print("Après removeAt(2) : ");
        list.display();
        System.out.println();

        // Test 6: getFirst et getLast
        System.out.println("--- Test getFirst() et getLast() ---");
        System.out.println("Premier élément : " + list.getFirst());
        System.out.println("Dernier élément : " + list.getLast());
        System.out.println();

        // Test 7: merge
        System.out.println("--- Test merge() ---");
        MyCircularLinkedList list2 = new MyCircularLinkedList();
        list2.add(100);
        list2.add(200);
        list2.add(300);

        System.out.print("Liste 1 : ");
        list.display();
        System.out.print("Liste 2 : ");
        list2.display();

        list.merge(list2);
        System.out.print("Après fusion : ");
        list.display();
        System.out.println();

        // Test 8: rotate
        System.out.println("--- Test rotate() ---");
        System.out.print("Avant rotation : ");
        list.display();

        list.rotate(3);
        System.out.print("Après rotate(3) (droite) : ");
        list.display();

        list.rotate(-2);
        System.out.print("Après rotate(-2) (gauche) : ");
        list.display();
        System.out.println();

        // Test 9: toDoublyLinkedList
        System.out.println("--- Test toDoublyLinkedList() ---");
        CH.MyDoublyLinkedList dll = list.toDoublyLinkedList();
        System.out.println("Liste convertie en liste doublement chaînée :");
        System.out.print("Taille : " + dll.size() + ", Éléments : ");
        for (int i = 0; i < dll.size(); i++) {
            System.out.print(dll.get(i) + " ");
        }
        System.out.println("\n");

        // Test 10: contains et size
        System.out.println("--- Test contains() et size() ---");
        System.out.println("Contient 100 ? " + list.contains(100));
        System.out.println("Contient 999 ? " + list.contains(999));
        System.out.println("Taille de la liste : " + list.size());
    }

    /**
     * Test de MyDoublyCircularLinkedList

    public static void testDoublyCircularList() {
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║  TEST EXERCICE 2.2 - MyDoublyCircularLinkedList          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        MyDoublyCircularLinkedList<String> list = new MyDoublyCircularLinkedList<>();

        // Test d'ajout
        System.out.println("--- Test addFirst() et addLast() ---");
        list.addLast("B");
        list.addLast("C");
        list.addFirst("A");
        list.addLast("D");

        System.out.print("Liste : ");
        list.display();
        System.out.print("Liste inversée : ");
        list.displayReverse();
        System.out.println();

        // Test addAt
        System.out.println("--- Test addAt() ---");
        list.addAt(2, "X");
        System.out.print("Après addAt(2, 'X') : ");
        list.display();
        System.out.println();

        // Test get et set
        System.out.println("--- Test get() et set() ---");
        System.out.println("get(0) : " + list.get(0));
        System.out.println("get(2) : " + list.get(2));
        list.set(2, "Y");
        System.out.print("Après set(2, 'Y') : ");
        list.display();
        System.out.println();

        // Test indexOf et contains
        System.out.println("--- Test indexOf() et contains() ---");
        System.out.println("indexOf('A') : " + list.indexOf("A"));
        System.out.println("indexOf('Y') : " + list.indexOf("Y"));
        System.out.println("contains('D') : " + list.contains("D"));
        System.out.println("contains('Z') : " + list.contains("Z"));
        System.out.println();

        // Test rotation
        System.out.println("--- Test rotate() ---");
        System.out.print("Avant rotation : ");
        list.display();

        list.rotate(2);
        System.out.print("Après rotate(2) : ");
        list.display();

        list.rotate(-3);
        System.out.print("Après rotate(-3) : ");
        list.display();
        System.out.println();

        // Test reverse
        System.out.println("--- Test reverse() ---");
        System.out.print("Avant reverse : ");
        list.display();
        list.reverse();
        System.out.print("Après reverse : ");
        list.display();
        System.out.println();

        // Test suppression
        System.out.println("--- Test removeAt() et remove() ---");
        System.out.print("Avant suppression : ");
        list.display();

        list.removeAt(2);
        System.out.print("Après removeAt(2) : ");
        list.display();

        list.remove("A");
        System.out.print("Après remove('A') : ");
        list.display();

        list.removeFirst();
        System.out.print("Après removeFirst() : ");
        list.display();

        list.removeLast();
        System.out.print("Après removeLast() : ");
        list.display();
        System.out.println();

        // Test propriétés
        System.out.println("--- Propriétés ---");
        System.out.println("Taille : " + list.size());
        System.out.println("Est vide ? " + list.isEmpty());

        list.clear();
        System.out.println("Après clear(), est vide ? " + list.isEmpty());
    }

    /**
     * Démonstration rapide des cas d'usage

    public static void demonstrationCasUsage() {
        System.out.println("\n╔════════════════════════════════════════════════════════════╗");
        System.out.println("║           DÉMONSTRATION - CAS D'USAGE                     ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝\n");

        // Cas d'usage 1: Playlist musicale
        System.out.println("🎵 CAS 1: Playlist musicale circulaire");
        MyDoublyCircularLinkedList<String> playlist = new MyDoublyCircularLinkedList<>();
        playlist.addLast("Song 1");
        playlist.addLast("Song 2");
        playlist.addLast("Song 3");
        playlist.addLast("Song 4");

        System.out.print("Playlist : ");
        playlist.display();

        System.out.println("Rotation de 2 chansons :");
        playlist.rotate(2);
        playlist.display();
        System.out.println();

        // Cas d'usage 2: File d'attente circulaire (Round Robin)
        System.out.println("⚙️  CAS 2: Ordonnancement Round Robin");
        MyCircularLinkedList processQueue = new MyCircularLinkedList();
        processQueue.add(1); // Process ID 1
        processQueue.add(2); // Process ID 2
        processQueue.add(3); // Process ID 3

        System.out.print("File de processus : ");
        processQueue.display();

        System.out.println("Simulation de 5 cycles d'exécution :");
        for (int i = 0; i < 5; i++) {
            System.out.println("  Cycle " + (i+1) + " : Exécution du processus " +
                    processQueue.getFirst());
            processQueue.rotate(1);
        }
        System.out.println();

        // Cas d'usage 3: Buffer circulaire
        System.out.println("💾 CAS 3: Buffer circulaire (derniers éléments)");
        MyDoublyCircularLinkedList<Integer> buffer = new MyDoublyCircularLinkedList<>();
        int bufferSize = 5;

        System.out.println("Ajout de 8 éléments dans un buffer de taille 5 :");
        for (int i = 1; i <= 8; i++) {
            if (buffer.size() >= bufferSize) {
                buffer.removeFirst();
            }
            buffer.addLast(i);
            System.out.print("  Après ajout de " + i + " : ");
            buffer.display();
        }
    }
}
 */