package VALIDATION;

import GP.MyGraph;
import GP.MyGraphVertex;
import SDA.MySinglyLinkedList;
import SDA.MySinglyLinkedListNode;

public class ValidationWorkflow {
    private MyGraph workflow;
    private MySinglyLinkedList<String> completedTasks;

    public ValidationWorkflow() {
        this.workflow = new MyGraph();
        this.completedTasks = new MySinglyLinkedList<>();
    }

    /**
     * Ajoute une tâche au workflow
     */
    public void addTask(String taskName) {
        workflow.addVertex(taskName);
        System.out.println("Tâche '" + taskName + "' ajoutée au workflow.");
    }

    /**
     * Définit qu'une tâche doit être complétée avant une autre
     * prerequisite -> task (prerequisite doit être fait avant task)
     */
    public void addDependency(String prerequisite, String task) {
        workflow.addEdge(prerequisite, task, 1);
        System.out.println("Dépendance ajoutée : '" + prerequisite + "' doit être complété avant '" + task + "'.");
    }

    /**
     * Marque une tâche comme complétée si toutes ses dépendances sont satisfaites
     */
    public boolean completeTask(String taskName) {
        MyGraphVertex task = workflow.getVertex(taskName);

        if (task == null) {
            System.out.println("Erreur : La tâche '" + taskName + "' n'existe pas.");
            return false;
        }

        if (completedTasks.contains(taskName)) {
            System.out.println("La tâche '" + taskName + "' est déjà complétée.");
            return true;
        }

        // Vérifier que tous les prérequis sont complétés
        MySinglyLinkedList<MyGraphVertex> predecessors = workflow.getPredecessors(taskName);
        MySinglyLinkedListNode<MyGraphVertex> pred = predecessors.getHead();

        while (pred != null) {
            if (!completedTasks.contains(pred.data.getLabel())) {
                System.out.println("Impossible de compléter '" + taskName + "' : la tâche prérequise '"
                        + pred.data.getLabel() + "' n'est pas encore complétée.");
                return false;
            }
            pred = pred.next;
        }

        // Tous les prérequis sont satisfaits, on peut compléter la tâche
        completedTasks.addLast(taskName);
        System.out.println("✓ Tâche '" + taskName + "' complétée avec succès !");
        return true;
    }

    /**
     * Vérifie si une tâche peut être complétée (tous ses prérequis sont satisfaits)
     */
    public boolean canCompleteTask(String taskName) {
        MyGraphVertex task = workflow.getVertex(taskName);

        if (task == null) {
            return false;
        }

        if (completedTasks.contains(taskName)) {
            return true;
        }

        MySinglyLinkedList<MyGraphVertex> predecessors = workflow.getPredecessors(taskName);
        MySinglyLinkedListNode<MyGraphVertex> pred = predecessors.getHead();

        while (pred != null) {
            if (!completedTasks.contains(pred.data.getLabel())) {
                return false;
            }
            pred = pred.next;
        }
        return true;
    }

    /**
     * Retourne la liste des tâches disponibles (qui peuvent être complétées maintenant)
     */
    public MySinglyLinkedList<String> getAvailableTasks() {
        MySinglyLinkedList<String> available = new MySinglyLinkedList<>();
        MySinglyLinkedListNode<MyGraphVertex> vNode = workflow.getVertices().getHead();

        while (vNode != null) {
            String taskName = vNode.data.getLabel();
            if (!completedTasks.contains(taskName) && canCompleteTask(taskName)) {
                available.addLast(taskName);
            }
            vNode = vNode.next;
        }
        return available;
    }

    /**
     * Vérifie si le workflow est valide (pas de cycles)
     */
    public boolean isValidWorkflow() {
        if (workflow.hasCycle()) {
            System.out.println("Erreur : Le workflow contient des dépendances circulaires !");
            return false;
        }
        return true;
    }

    /**
     * Vérifie si toutes les tâches sont complétées
     */
    public boolean isComplete() {
        return completedTasks.size() == workflow.getVertices().size();
    }

    /**
     * Affiche l'état du workflow
     */
    public void displayStatus() {
        System.out.println("\n===== ÉTAT DU WORKFLOW =====");
        System.out.println("Tâches complétées : " + completedTasks.size() + " / " + workflow.getVertices().size());

        System.out.print("Complétées : ");
        if (completedTasks.isEmpty()) {
            System.out.println("Aucune");
        } else {
            MySinglyLinkedListNode<String> node = completedTasks.getHead();
            while (node != null) {
                System.out.print(node.data);
                if (node.next != null) System.out.print(", ");
                node = node.next;
            }
            System.out.println();
        }

        MySinglyLinkedList<String> available = getAvailableTasks();
        System.out.print("Disponibles : ");
        if (available.isEmpty()) {
            System.out.println("Aucune");
        } else {
            MySinglyLinkedListNode<String> node = available.getHead();
            while (node != null) {
                System.out.print(node.data);
                if (node.next != null) System.out.print(", ");
                node = node.next;
            }
            System.out.println();
        }
        System.out.println("============================\n");
    }

    /**
     * Réinitialise le workflow (efface toutes les tâches complétées)
     */
    public void reset() {
        completedTasks.clear();
        System.out.println("Workflow réinitialisé.");
    }

    /**
     * Getter pour accéder au graphe (nécessaire pour getAvailableTasks)
     */
    private MySinglyLinkedList<MyGraphVertex> getVertices() {
        return workflow.getVertices();
    }
}