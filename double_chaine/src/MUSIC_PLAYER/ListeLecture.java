package MUSIC_PLAYER;
import CH.MyDoublyLinkedList;
import CH.MyDoublyLinkedListNode;

import java.time.Duration;

public class ListeLecture {
    private MyDoublyLinkedList<Morceau> list;
    private MyDoublyLinkedListNode<Morceau> en_cours;

    public ListeLecture() {
        this.list = new MyDoublyLinkedList<>();
        this.en_cours = null;
    }

    public void ajouterMorceau(Morceau morceau) {
        list.addLast(morceau);
        System.out.println("Morceau ajouté : " + morceau);

        if (list.size() == 1) {
            en_cours = list.getHead();
        }
    }

    public boolean supprimerMorceau(Morceau morceau) {
        if (en_cours != null && en_cours.data.equals(morceau)) {
            if (en_cours.next != null) {
                en_cours = en_cours.next;
            } else if (en_cours.prev != null) {
                en_cours = en_cours.prev;
            } else {
                en_cours = null;
            }
        }

        boolean supprime = list.removeValue(morceau);
        if (supprime) {
            System.out.println("Morceau supprimé : " + morceau);
        }
        return supprime;
    }

    public void commencerLecture() {
        if (list.isEmpty()) {
            System.out.println("La liste de lecture est vide !");
            return;
        }

        en_cours = list.getHead();
        System.out.println("▶ Lecture en cours : " + en_cours.data);
    }

    public void jouerSuivant() {
        if (list.isEmpty()) {
            System.out.println("La liste de lecture est vide !");
            en_cours = null;
            return;
        }

        if (en_cours == null) {
            commencerLecture();
            return;
        }

        if (en_cours.next != null) {
            en_cours = en_cours.next;
            System.out.println("▶ Lecture en cours : " + en_cours.data);
        } else {
            System.out.println("⏹ Fin de la liste de lecture !");
            en_cours = null;
        }
    }

    public void jouerPrecedent() {
        if (list.isEmpty()) {
            System.out.println("La liste de lecture est vide !");
            en_cours = null;
            return;
        }

        if (en_cours == null) {
            System.out.println("Aucun morceau en cours. Utilisez commencerLecture().");
            return;
        }

        if (en_cours.prev != null) {
            en_cours = en_cours.prev;
            System.out.println("▶ Lecture en cours : " + en_cours.data);
        } else {
            System.out.println("⏮ Déjà au début de la liste !");
        }
    }

    public void afficherMorceauEnCours() {
        if (en_cours == null) {
            System.out.println("Aucun morceau en cours de lecture.");
        } else {
            System.out.println("🎵 En cours : " + en_cours.data);
        }
    }

    public void afficherListeLecture() {
        if (list.isEmpty()) {
            System.out.println("La liste de lecture est vide.");
            return;
        }

        System.out.println("\n=== Liste de lecture ===");
        MyDoublyLinkedListNode<Morceau> current = list.getHead();
        int index = 1;

        while (current != null) {
            String marqueur = (current == en_cours) ? "▶ " : "  ";
            System.out.println(marqueur + index + ". " + current.data);
            current = current.next;
            index++;
        }
        System.out.println("========================\n");
    }

    public int nombreDeMorceaux() {
        return list.size();
    }

    public Duration dureeTotal() {
        Duration total = Duration.ZERO;
        MyDoublyLinkedListNode<Morceau> current = list.getHead();

        while (current != null) {
            total = total.plus(current.data.getDuree());
            current = current.next;
        }

        return total;
    }

    public MyDoublyLinkedList<Morceau> getList() {
        return list;
    }

    public Morceau getMorceauEnCours() {
        return (en_cours != null) ? en_cours.data : null;
    }
}