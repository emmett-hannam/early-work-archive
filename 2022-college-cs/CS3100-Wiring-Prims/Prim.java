
import java.util.Map;

public class Prim {
    Node[] nodes;
    Map<String, Integer> index;

    public Prim(Node[] nodes, Map<String, Integer> index) {
        this.nodes = nodes;
        this.index = index;
        prim();
    }

    public void prim() {
        MinHeap<Node> pq = new MinHeap<>();
        MinHeap<Node> pq2 = new MinHeap<>();
        nodes[0].setWeight(0);
        nodes[0].see();
        nodes[0].setParent(null);
        pq.push(nodes[0]);
        int sum = 0;

        while (pq.size() > 0) {
            Node v = pq.poll();
            sum += v.lowest_weight;
            System.out.println("PQ= Polled: " + v.getId() + " " + sum);

            for (int i = 0; i < v.edges.size(); i++) {
                //System.out.println("Potential: " + v.edges.get(i).n1.id + " " + v.edges.get(i).n2.id);
                if (isConnectable(v.edges.get(i).n1, v.edges.get(i).n2)) {
                    //System.out.println("Connected:" + v.edges.get(i).n1.id + " " + v.edges.get(i).n2.id);
                    if (v.edges.get(i).n2.getSwitchType().equals(Type.PRESWITCH) && v.edges.get(i).n1.getSwitchType().equals(Type.PRESWITCH)) {
                        pqAdd(pq, v, i);
                    }
                    else {
                        pqAdd(pq2, v, i);
                    }
                }
            }
        }
        while (pq2.size() > 0) {
            Node v = pq2.poll();
            sum += v.lowest_weight;
            System.out.println("PQ2= Polled: " + v.getId() + " " + sum);
            for (int i = 0; i < v.edges.size(); i++) {
                //System.out.println("Potential: " + v.edges.get(i).n1.id + " " + v.edges.get(i).n2.id);
                if (isConnectable(v.edges.get(i).n1, v.edges.get(i).n2)) {
                    //System.out.println("Connected:" + v.edges.get(i).n1.id + " " + v.edges.get(i).n2.id);
                        pqAdd(pq2, v, i);
                }
            }
        }
        System.out.println(sum);
    }

    public void pqAdd(MinHeap<Node> pq, Node v, int i) {
        Edge e = v.edges.get(i);
        if (!e.n2.seen()) {
            e.n2.setWeight(v.edges.get(i).getCount());
            e.n2.see();
            e.n2.parent = v.id;

            System.out.println("1st: " + e.n2.getParent() + "->" + e.n2.getId() + ": " + e.n2.getLowestWeight());

            pq.push(e.n2);
        } else if (e.n2.seen()
                && e.getCount() < e.n2.lowest_weight) {
            e.n2.setParent(v.id);
            e.n2.setWeight(e.getCount());

            System.out.println("Reweighed: " + e.n2.getParent() + "->" + e.n2.getId() + ": " + e.n2.getLowestWeight());

            pq.heapify();
        }
    }

    public boolean isConnectable(Node n1, Node n2) {
        if (n1.getSwitchType().equals(n2.getSwitchType()) && n1.getWhichSwitch().equals(n2.getWhichSwitch()) && !n2.getSwitchType().equals(Type.SWITCH)) {
            return true;
        }
        else if (n1.getSwitchType().equals(Type.PRESWITCH) && n2.getSwitchType().equals(Type.SWITCH)) {
            return true;
        }
        else if (n1.getSwitchType().equals(Type.SWITCH) && n2.getWhichSwitch().equals(n1.getId())) {
            return true;
        }
        else {
            return false;
        }
    }

    public void testIsConnectable() {
        System.out.println(nodes[0].id + ":" + nodes[1]);
        System.out.println(isConnectable(nodes[0], nodes[1]));

        System.out.println(nodes[0].id + ":" + nodes[4]);
        System.out.println(isConnectable(nodes[0], nodes[4]));

        System.out.println(nodes[4].id + ":" + nodes[0]);
        System.out.println(isConnectable(nodes[4], nodes[0]));

        System.out.println(nodes[2].id + ":" + nodes[1]);
        System.out.println(isConnectable(nodes[2], nodes[1]));

        System.out.println(nodes[3].id + ":" + nodes[4]);
        System.out.println(isConnectable(nodes[3], nodes[4]));
    }
}
