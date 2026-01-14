package TRANSFORMATION;

import GP.MyGraph;
import GP.MyGraphVertex;
import GP.MyGraphEdge;
import SDA.MySinglyLinkedListNode;

public class MyUndirectedGraph extends MyGraph {

    public void addEdge(String from, String to, int weight) {

        if (weight % 2 != 0) {
            System.out.println("Arête refusée (poids impair) : "
                    + from + " - " + to + " (" + weight + ")");
            return;
        }

        MyGraphVertex source = getVertex(from);
        MyGraphVertex dest = getVertex(to);

        if (source == null || dest == null) {
            return;
        }

        if (!hasEdge(from, to)) {
            source.getAdjacencyList().addLast(new MyGraphEdge(dest, weight));
        }

        if (!hasEdge(to, from)) {
            dest.getAdjacencyList().addLast(new MyGraphEdge(source, weight));
        }
    }

    /**
     * Supprime une arête non orientée
     */
    @Override
    public void removeEdge(String from, String to) {
        super.removeEdge(from, to);
        super.removeEdge(to, from);
    }

    /**
     * Nombre réel d'arêtes (divisé par 2)
     */
    @Override
    public int edgeCount() {
        return super.edgeCount() / 2;
    }

    /**
     * Degré d'un sommet (graphe non orienté)
     */
    public int degree(String label) {
        return outDegree(label);
    }
}
