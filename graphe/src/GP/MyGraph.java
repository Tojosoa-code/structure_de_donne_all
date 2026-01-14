package GP;

import SDA.MyQueue;
import SDA.MySinglyLinkedList;
import SDA.MySinglyLinkedListNode;
import SDA.MyStack;

public class MyGraph {
    private MySinglyLinkedList<MyGraphVertex> vertices;

    public MyGraph() {
        this.vertices = new MySinglyLinkedList<MyGraphVertex>();
    }

    public void addVertex(String label) {
        if (getVertex(label) == null) {
            vertices.addLast(new MyGraphVertex(label));
        }
    }

    public void removeVertex(String label) {
        MyGraphVertex toRemove = getVertex(label);
        if (toRemove == null) return;

        MySinglyLinkedListNode<MyGraphVertex> vNode = vertices.getHead();
        while (vNode != null) {
            MyGraphVertex v = vNode.data;
            MySinglyLinkedListNode<MyGraphEdge> eNode = v.getAdjacencyList().getHead();
            while (eNode != null) {
                if (eNode.data.destination == toRemove) {
                    v.getAdjacencyList().removeValue(eNode.data);
                    break;
                }
                eNode = eNode.next;
            }
            vNode = vNode.next;
        }
        vertices.removeValue(toRemove);
    }

    public void addEdge(String from, String to, int weight) {
        MyGraphVertex source = getVertex(from);
        MyGraphVertex dest = getVertex(to);
        if (source == null || dest == null) return;

        MySinglyLinkedListNode<MyGraphEdge> eNode = source.getAdjacencyList().getHead();
        while (eNode != null) {
            if (eNode.data.destination == dest) return;
            eNode = eNode.next;
        }
        source.getAdjacencyList().addLast(new MyGraphEdge(dest, weight));
    }

    public void removeEdge(String from, String to) {
        MyGraphVertex source = getVertex(from);
        MyGraphVertex dest = getVertex(to);
        if (source == null || dest == null) return;

        MySinglyLinkedListNode<MyGraphEdge> eNode = source.getAdjacencyList().getHead();
        while (eNode != null) {
            if (eNode.data.destination == dest) {
                source.getAdjacencyList().removeValue(eNode.data);
                return;
            }
            eNode = eNode.next;
        }
    }

    public MyGraphVertex getVertex(String label) {
        MySinglyLinkedListNode<MyGraphVertex> current = vertices.getHead();
        while (current != null) {
            if (current.data.getLabel().equals(label)) return current.data;
            current = current.next;
        }
        return null;
    }

    public void display() {
        MySinglyLinkedListNode<MyGraphVertex> vNode = vertices.getHead();
        while (vNode != null) {
            MyGraphVertex v = vNode.data;
            System.out.print(v.getLabel() + " -> ");
            MySinglyLinkedListNode<MyGraphEdge> eNode = v.getAdjacencyList().getHead();
            while (eNode != null) {
                System.out.print("(" + eNode.data.destination.getLabel() + ", " + eNode.data.weight + ") ");
                eNode = eNode.next;
            }
            System.out.println();
            vNode = vNode.next;
        }
    }

    public void dfs(String startLabel) {
        MyGraphVertex start = getVertex(startLabel);
        if (start == null) return;

        MyStack<MyGraphVertex> stack = new MyStack<MyGraphVertex>();
        MySinglyLinkedList<MyGraphVertex> visited = new MySinglyLinkedList<MyGraphVertex>();
        stack.push(start);

        while (!stack.isEmpty()) {
            MyGraphVertex current = stack.pop();
            if (!visited.contains(current)) {
                System.out.print(current.getLabel() + " ");
                visited.addLast(current);
                MySinglyLinkedListNode<MyGraphEdge> eNode = current.getAdjacencyList().getHead();
                while (eNode != null) {
                    stack.push(eNode.data.destination);
                    eNode = eNode.next;
                }
            }
        }
        System.out.println();
    }

    public void bfs(String startLabel) {
        MyGraphVertex start = getVertex(startLabel);
        if (start == null) return;

        MyQueue<MyGraphVertex> queue = new MyQueue<MyGraphVertex>();
        MySinglyLinkedList<MyGraphVertex> visited = new MySinglyLinkedList<>();
        queue.enqueue(start);

        while (!queue.isEmpty()) {
            MyGraphVertex current = queue.dequeue();
            if (!visited.contains(current)) {
                System.out.print(current.getLabel() + " ");
                visited.addLast(current);
                MySinglyLinkedListNode<MyGraphEdge> eNode = current.getAdjacencyList().getHead();
                while (eNode != null) {
                    queue.enqueue(eNode.data.destination);
                    eNode = eNode.next;
                }
            }
        }
        System.out.println();
    }

    public boolean hasCycle() {
        MySinglyLinkedList<MyGraphVertex> visited = new MySinglyLinkedList<MyGraphVertex>();
        MySinglyLinkedList<MyGraphVertex> recStack = new MySinglyLinkedList<MyGraphVertex>();
        MySinglyLinkedListNode<MyGraphVertex> vNode = vertices.getHead();

        while (vNode != null) {
            if (hasCycleUtil(vNode.data, visited, recStack)) {
                return true;
            }
            vNode = vNode.next;
        }
        return false;
    }

    private boolean hasCycleUtil(MyGraphVertex v, MySinglyLinkedList<MyGraphVertex> visited, MySinglyLinkedList<MyGraphVertex> recStack) {
        if (recStack.contains(v)) return true;
        if (visited.contains(v)) return false;

        visited.addLast(v);
        recStack.addLast(v);

        MySinglyLinkedListNode<MyGraphEdge> eNode = v.getAdjacencyList().getHead();
        while (eNode != null) {
            if (hasCycleUtil(eNode.data.destination, visited, recStack)) {
                return true;
            }
            eNode = eNode.next;
        }
        recStack.removeValue(v);
        return false;
    }

    public int inDegree(String label) {
        MyGraphVertex target = getVertex(label);
        if (target == null) return -1;

        int count = 0;
        MySinglyLinkedListNode<MyGraphVertex> vNode = vertices.getHead();
        while (vNode != null) {
            MySinglyLinkedListNode<MyGraphEdge> eNode = vNode.data.getAdjacencyList().getHead();
            while (eNode != null) {
                if (eNode.data.destination == target) {
                    count++;
                }
                eNode = eNode.next;
            }
            vNode = vNode.next;
        }
        return count;
    }

    public int outDegree(String label) {
        MyGraphVertex target = getVertex(label);
        if (target == null) return -1;
        return target.getAdjacencyList().size();
    }

    public boolean isEmpty() {
        return vertices.isEmpty();
    }

    /**
     * 1. Vérifie l'existence d'une arête entre deux sommets
     */
    public boolean hasEdge(String from, String to) {
        MyGraphVertex source = getVertex(from);
        MyGraphVertex dest = getVertex(to);

        if (source == null || dest == null) {
            return false;
        }

        MySinglyLinkedListNode<MyGraphEdge> eNode = source.getAdjacencyList().getHead();
        while (eNode != null) {
            if (eNode.data.destination == dest) {
                return true;
            }
            eNode = eNode.next;
        }
        return false;
    }

    /**
     * 2. Retourne le poids de l'arête entre deux sommets
     * Retourne -1 si l'arête n'existe pas
     */
    public int getEdgeWeight(String from, String to) {
        MyGraphVertex source = getVertex(from);
        MyGraphVertex dest = getVertex(to);

        if (source == null || dest == null) {
            return -1;
        }

        MySinglyLinkedListNode<MyGraphEdge> eNode = source.getAdjacencyList().getHead();
        while (eNode != null) {
            if (eNode.data.destination == dest) {
                return eNode.data.weight;
            }
            eNode = eNode.next;
        }
        return -1;
    }

    /**
     * 3. Retourne le nombre total d'arêtes dans le graphe
     */
    public int edgeCount() {
        int count = 0;
        MySinglyLinkedListNode<MyGraphVertex> vNode = vertices.getHead();

        while (vNode != null) {
            count += vNode.data.getAdjacencyList().size();
            vNode = vNode.next;
        }
        return count;
    }

    /**
     * 4. Vérifie si le graphe est complet
     * Un graphe est complet si chaque sommet a une arête vers tous les autres sommets
     */
    public boolean isComplete() {
        int n = vertices.size();
        if (n <= 1) {
            return true;
        }

        MySinglyLinkedListNode<MyGraphVertex> vNode = vertices.getHead();
        while (vNode != null) {
            MyGraphVertex v = vNode.data;

            // Chaque sommet doit avoir exactement (n-1) arêtes sortantes
            if (v.getAdjacencyList().size() != n - 1) {
                return false;
            }

            // Vérifier que ce sommet a une arête vers tous les autres sommets
            MySinglyLinkedListNode<MyGraphVertex> otherNode = vertices.getHead();
            while (otherNode != null) {
                if (otherNode.data != v) {
                    boolean foundEdge = false;
                    MySinglyLinkedListNode<MyGraphEdge> eNode = v.getAdjacencyList().getHead();
                    while (eNode != null) {
                        if (eNode.data.destination == otherNode.data) {
                            foundEdge = true;
                            break;
                        }
                        eNode = eNode.next;
                    }
                    if (!foundEdge) {
                        return false;
                    }
                }
                otherNode = otherNode.next;
            }
            vNode = vNode.next;
        }
        return true;
    }

    /**
     * 5. Retourne la liste des successeurs d'un sommet
     */
    public MySinglyLinkedList<MyGraphVertex> getSuccessors(String label) {
        MyGraphVertex vertex = getVertex(label);
        MySinglyLinkedList<MyGraphVertex> successors = new MySinglyLinkedList<>();

        if (vertex == null) {
            return successors;
        }

        MySinglyLinkedListNode<MyGraphEdge> eNode = vertex.getAdjacencyList().getHead();
        while (eNode != null) {
            successors.addLast(eNode.data.destination);
            eNode = eNode.next;
        }
        return successors;
    }

    /**
     * 6. Retourne la liste des prédécesseurs d'un sommet
     */
    public MySinglyLinkedList<MyGraphVertex> getPredecessors(String label) {
        MyGraphVertex target = getVertex(label);
        MySinglyLinkedList<MyGraphVertex> predecessors = new MySinglyLinkedList<>();

        if (target == null) {
            return predecessors;
        }

        MySinglyLinkedListNode<MyGraphVertex> vNode = vertices.getHead();
        while (vNode != null) {
            MyGraphVertex v = vNode.data;
            MySinglyLinkedListNode<MyGraphEdge> eNode = v.getAdjacencyList().getHead();
            while (eNode != null) {
                if (eNode.data.destination == target) {
                    predecessors.addLast(v);
                    break;
                }
                eNode = eNode.next;
            }
            vNode = vNode.next;
        }
        return predecessors;
    }

    public MySinglyLinkedList<MyGraphVertex> getVertices() {
        return this.vertices;
    }

    public int vertexCount() {
        return vertices.size();
    }
}
