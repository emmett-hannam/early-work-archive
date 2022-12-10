
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Runner {
    static Scanner scan;
    static Node[] nodes;
    static Map<String, Integer> index;

    public static void main(String[] args) {
        prep();
        //printOut();
        Prim p = new Prim(nodes, index);
        close();
    }

    public static void close() {
        scan.close();
    }

    public static void prep() {
        scan = new Scanner(System.in);
        int parts = scan.nextInt();
        nodes = new Node[parts];

        int connections = scan.nextInt();
        //scan.nextLine();

        index = new HashMap<>();
        scanNodes(parts);
        scanConnections(connections);
    }

    private static void scanConnections(int connections) {
        String n1 = "", n2 = "";
        int weight = 0;

        for (int i = 0; i < connections; i++) {
            n1 = scan.next();
            n2 = scan.next();
            weight = scan.nextInt();
            //scan.nextLine();

            nodes[index.get(n1)].add(new Edge(nodes[index.get(n1)], nodes[index.get(n2)], weight));
            nodes[index.get(n2)].add(new Edge(nodes[index.get(n2)], nodes[index.get(n1)], weight));
        }
    }

    public static void scanNodes(int parts) {
        String id = "";
        String type = "";
        String whichSwitch = "";

        for (int i = 0; i < parts; i++) {
            id = scan.next();
            type = scan.next();
            //scan.nextLine();

            if (type.equals("switch")) { whichSwitch = id; }
            makeNode(id, type, whichSwitch, i);
            index.put(id, i);
        }
    }

    public static void makeNode(String id, String type, String whichSwitch, int i) {
        if (type.equals("light")) {
            nodes[i] = new Node(id, type, whichSwitch);
        }
        else {
            nodes[i] = new Node(id, type);
        }
    }

    public static void printOut() {
        for (int i = 0; i < nodes.length; i++) {
            System.out.println(nodes[i]);
        }
    }
}
