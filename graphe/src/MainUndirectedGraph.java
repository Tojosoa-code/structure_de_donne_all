import TRANSFORMATION.MyUndirectedGraph;

public class MainUndirectedGraph {
    public static void main(String[] args) {

        MyUndirectedGraph graph = new MyUndirectedGraph();

        // Ajout des sommets
        graph.addVertex("A");
        graph.addVertex("B");
        graph.addVertex("C");
        graph.addVertex("D");

        // Arêtes avec poids PAIRS (acceptées)
        graph.addEdge("A", "B", 2);
        graph.addEdge("A", "C", 4);
        graph.addEdge("B", "D", 6);

        // Arêtes avec poids IMPAIRS (refusées)
        graph.addEdge("A", "D", 3);
        graph.addEdge("C", "D", 5);

        System.out.println("\n--- Affichage du graphe ---");
        graph.display();

    }
}
