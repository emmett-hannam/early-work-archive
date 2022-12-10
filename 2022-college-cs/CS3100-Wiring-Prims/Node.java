
import java.util.ArrayList;

public class Node implements Comparable<Node> {
    String type;
    String id;
    ArrayList<Edge> edges;
    String parent;
    boolean known;
    String whichSwitch;
    Type switchPlacement;
    //Help
    int lowest_weight;

    public Node(String id, String type) {
        this(id, type, "");
    }

    public Node(String id, String type, String whichSwitch) {
        this.type = type;
        this.id = id;
        this.whichSwitch = whichSwitch;

        setType();
        edges = new ArrayList<>();
        parent = null;
        known = false;

        //Help
        lowest_weight = Integer.MAX_VALUE;
    }

    public String getId() {
        return id;
    }

    public String getParent() {
        return parent;
    }

    public void setType() {
        if (type.equals("breaker") || type.equals("outlet") || type.equals("box")) {
            switchPlacement = Type.PRESWITCH;
        }
        else if (type.equals("light")) {
            switchPlacement = Type.POSTSWITCH;
        }
        else if (type.equals("switch")) {
            switchPlacement = Type.SWITCH;
        }
    }

    public Type getSwitchType() {
        return switchPlacement;
    }

    public void see() {
        known = true;
    }

    public boolean seen() {
        return known;
    }

    public String getWhichSwitch() {
        return whichSwitch;
    }

    public void setParent(String s) {
        parent = s;
    }

    public void add(Edge e) {
        edges.add(e);
    }

    public void setWeight(int i) {
        this.lowest_weight = i;
    }

    public int getLowestWeight() {
        return lowest_weight;
    }


    public String toString() {
        String s = id + ": " + getSwitchType() + " " + getWhichSwitch() + "\n";
        for (int i = 0; i < edges.size(); i++) {
            s += edges.get(i) + "\n";
        }
        return s;
    }

    public boolean equals(Node n) {
        return n.id.equals(this.getId());
    }

    @Override
    public int compareTo(Node o) {
        return  this.getLowestWeight() - o.getLowestWeight();
    }
}
