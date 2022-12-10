public class Box{
    private String name;
    private int cost;
    public Box(String name, int cost) {
        this.name = name;
        this.cost = cost;
    }

    public String toString() {
        return name + " " + cost;
    }

    public int compareToCost(Box o) {
        return this.cost - o.cost;
    }

    public int compareToName(Box o) {
        return o.name.compareTo(this.name);
    }
}
