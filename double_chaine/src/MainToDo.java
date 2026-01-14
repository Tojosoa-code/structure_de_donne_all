import TODO.ToDo;
import TODO.ToDoList;
import TODO.ToDoListReport;

import java.time.LocalDateTime;

public class MainToDo {
    public static void main(String[] args) {
        // Créer une ToDoList et un ToDoListReport
        ToDoList maListe = new ToDoList();
        ToDoListReport monRapport = new ToDoListReport();

        // Créer quelques tâches
        maListe.creerTache("Faire les courses",
                "Acheter du pain et du lait",
                LocalDateTime.now().plusDays(1));

        maListe.creerTache("Étudier Java",
                "Réviser les listes chaînées",
                LocalDateTime.now().plusDays(2));

        maListe.creerTache("Appeler le médecin",
                "Prendre rendez-vous",
                LocalDateTime.now().plusHours(5));

        // Afficher les tâches à faire
        maListe.afficherTaches();

        // Marquer une tâche comme effectuée
        ToDo tacheTerminee = maListe.marquerCommeEffectuee(0);

        // Ajouter la tâche au rapport
        monRapport.ajouterTacheEffectuee(tacheTerminee);

        // Afficher les tâches à faire (mise à jour)
        maListe.afficherTaches();

        // Afficher le rapport des tâches effectuées
        monRapport.afficherTachesEffectuees();
    }
}