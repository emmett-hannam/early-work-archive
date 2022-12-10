
public class Edge {
    Node n1;
    Node n2;
    int count;

    public Edge(Node start, Node end, int weight) {
        this.n1 = start;
        this.n2 = end;
        this.count = weight;
    }

    public int getCount() {
        return count;
    }

    public String toString() {
        return n1.id + "->" + n2.id + ": " + count;
    }
}
