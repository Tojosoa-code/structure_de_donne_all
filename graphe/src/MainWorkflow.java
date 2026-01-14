import VALIDATION.ValidationWorkflow;


public class MainWorkflow {
    public static void main(String[] args) {
        System.out.println("=== SYSTÈME DE WORKFLOW DE VALIDATION ===\n");

        // Créer un workflow pour un processus de développement
        ValidationWorkflow devWorkflow = new ValidationWorkflow();

        // Ajouter les tâches
        System.out.println("--- Ajout des tâches ---");
        devWorkflow.addTask("Analyse");
        devWorkflow.addTask("Design");
        devWorkflow.addTask("Développement");
        devWorkflow.addTask("Tests unitaires");
        devWorkflow.addTask("Tests intégration");
        devWorkflow.addTask("Revue de code");
        devWorkflow.addTask("Déploiement");

        // Définir les dépendances
        System.out.println("\n--- Définition des dépendances ---");
        devWorkflow.addDependency("Analyse", "Design");
        devWorkflow.addDependency("Design", "Développement");
        devWorkflow.addDependency("Développement", "Tests unitaires");
        devWorkflow.addDependency("Développement", "Revue de code");
        devWorkflow.addDependency("Tests unitaires", "Tests intégration");
        devWorkflow.addDependency("Revue de code", "Tests intégration");
        devWorkflow.addDependency("Tests intégration", "Déploiement");

        // Vérifier la validité du workflow
        System.out.println("\n--- Validation du workflow ---");
        if (devWorkflow.isValidWorkflow()) {
            System.out.println("✓ Le workflow est valide (pas de dépendances circulaires)");
        }

        // Afficher l'état initial
        devWorkflow.displayStatus();

        // Essayer de compléter les tâches dans l'ordre
        System.out.println("--- Exécution du workflow ---\n");

        // Tâche 1 : Analyse (devrait réussir)
        devWorkflow.completeTask("Analyse");
        devWorkflow.displayStatus();

        // Tâche 2 : Essayer de faire le Développement avant le Design (devrait échouer)
        devWorkflow.completeTask("Développement");
        System.out.println();

        // Tâche 3 : Design (devrait réussir)
        devWorkflow.completeTask("Design");
        devWorkflow.displayStatus();

        // Tâche 4 : Développement (devrait réussir maintenant)
        devWorkflow.completeTask("Développement");
        devWorkflow.displayStatus();

        // Tâches 5 et 6 : Tests unitaires et Revue de code
        devWorkflow.completeTask("Tests unitaires");
        devWorkflow.completeTask("Revue de code");
        devWorkflow.displayStatus();

        // Tâche 7 : Tests d'intégration
        devWorkflow.completeTask("Tests intégration");
        devWorkflow.displayStatus();

        // Tâche 8 : Déploiement
        devWorkflow.completeTask("Déploiement");
        devWorkflow.displayStatus();

        // Vérifier si le workflow est terminé
        if (devWorkflow.isComplete()) {
            System.out.println("✓✓✓ WORKFLOW COMPLÉTÉ AVEC SUCCÈS ! ✓✓✓");
        }

        // Test avec un workflow invalide (cycle)
        System.out.println("\n\n=== TEST AVEC DÉPENDANCE CIRCULAIRE ===\n");
        ValidationWorkflow invalidWorkflow = new ValidationWorkflow();
        invalidWorkflow.addTask("A");
        invalidWorkflow.addTask("B");
        invalidWorkflow.addTask("C");
        invalidWorkflow.addDependency("A", "B");
        invalidWorkflow.addDependency("B", "C");
        invalidWorkflow.addDependency("C", "A"); // Cycle !

        invalidWorkflow.isValidWorkflow();
    }
}

