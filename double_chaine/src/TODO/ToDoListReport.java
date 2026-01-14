package TODO;
import CH.MyDoublyLinkedList;

public class ToDoListReport {
    private MyDoublyLinkedList<ToDo> liste_tache_effectuee;

    // Constructeur
    public ToDoListReport() {
        this.liste_tache_effectuee = new MyDoublyLinkedList<>();
    }

    // Ajouter une tâche effectuée
    public void ajouterTacheEffectuee(ToDo tache) {
        if (tache.isFinished()) {
            liste_tache_effectuee.addLast(tache);
            System.out.println("Tâche ajoutée au rapport : " + tache.getTitle());
        } else {
            System.out.println("Erreur : La tâche n'est pas marquée comme terminée.");
        }
    }

    // Afficher toutes les tâches effectuées
    public void afficherTachesEffectuees() {
        if (liste_tache_effectuee.isEmpty()) {
            System.out.println("Aucune tâche effectuée.");
            return;
        }

        System.out.println("\n=== Rapport des tâches effectuées ===");
        for (int i = 0; i < liste_tache_effectuee.size(); i++) {
            ToDo tache = liste_tache_effectuee.get(i);
            System.out.println(i + ". " + tache.getTitle() +
                    " - Terminée le : " + tache.getFinishedAt());
        }
    }

    // Obtenir le nombre de tâches effectuées
    public int nombreDeTachesEffectuees() {
        return liste_tache_effectuee.size();
    }

    // Obtenir la liste
    public MyDoublyLinkedList<ToDo> getListe() {
        return liste_tache_effectuee;
    }
}