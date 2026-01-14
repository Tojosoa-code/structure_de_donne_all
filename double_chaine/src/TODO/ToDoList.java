package TODO;
import CH.MyDoublyLinkedList;

public class ToDoList {
    private MyDoublyLinkedList<ToDo> liste_tache_a_faire;

    // Constructeur
    public ToDoList() {
        this.liste_tache_a_faire = new MyDoublyLinkedList<>();
    }

    // Créer une nouvelle tâche et l'ajouter à la liste
    public void creerTache(String title, String description, java.time.LocalDateTime mustBeFinishedAt) {
        ToDo nouvelleTache = new ToDo(title, description, mustBeFinishedAt);
        liste_tache_a_faire.addLast(nouvelleTache);
        System.out.println("Tâche créée : " + title);
    }

    // Supprimer une tâche de la liste
    public boolean supprimerTache(ToDo tache) {
        return liste_tache_a_faire.removeValue(tache);
    }

    // Marquer une tâche comme effectuée et la retirer de la liste
    public ToDo marquerCommeEffectuee(int index) {
        if (index < 0 || index >= liste_tache_a_faire.size()) {
            throw new IndexOutOfBoundsException("Index invalide");
        }

        ToDo tache = liste_tache_a_faire.get(index);
        tache.markAsFinished();
        liste_tache_a_faire.removeAt(index);
        System.out.println("Tâche marquée comme effectuée : " + tache.getTitle());
        return tache;
    }

    // Afficher toutes les tâches à faire
    public void afficherTaches() {
        if (liste_tache_a_faire.isEmpty()) {
            System.out.println("Aucune tâche à faire.");
            return;
        }

        System.out.println("\n=== Liste des tâches à faire ===");
        for (int i = 0; i < liste_tache_a_faire.size(); i++) {
            ToDo tache = liste_tache_a_faire.get(i);
            System.out.println(i + ". " + tache.getTitle() +
                    " - À finir avant : " + tache.getMustBeFinishedAt());
        }
    }

    // Obtenir une tâche par index
    public ToDo getTache(int index) {
        return liste_tache_a_faire.get(index);
    }

    // Obtenir le nombre de tâches
    public int nombreDeTaches() {
        return liste_tache_a_faire.size();
    }

    // Obtenir la liste
    public MyDoublyLinkedList<ToDo> getListe() {
        return liste_tache_a_faire;
    }
}