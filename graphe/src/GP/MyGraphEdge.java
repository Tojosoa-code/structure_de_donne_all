package GP;

public class MyGraphEdge {
    public MyGraphVertex destination;
    public int weight;

    public MyGraphEdge(MyGraphVertex destination, int weight) {
        this.destination = destination;
        this.weight = weight;
    }
}