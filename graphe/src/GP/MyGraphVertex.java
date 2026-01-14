package GP;

import SDA.MySinglyLinkedList;

public class MyGraphVertex {
    private String label;
    private MySinglyLinkedList<MyGraphEdge> adjacencyList;

    public MyGraphVertex(String label) {
        this.label = label;
        this.adjacencyList = new MySinglyLinkedList<MyGraphEdge>();
    }

    public MySinglyLinkedList<MyGraphEdge> getAdjacencyList() {
        return this.adjacencyList;
    }

    public String getLabel() {
        return this.label;
    }
}