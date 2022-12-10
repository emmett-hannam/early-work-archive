public class Room {
    private int init_cap, new_cap;
    public Room(int init_cap, int new_cap) {
        this.init_cap = init_cap;
        this.new_cap = new_cap;
    }
    public double compareToDiff(Room r) { return (r.getNew_cap() - r.getInit_cap()) - (this.getNew_cap() - this.getInit_cap()); }

    public double compareToRatio(Room r) {
        return r.ratio() - this.ratio();
    }

    public int getInit_cap() {
        return init_cap;
    }

    public int getNew_cap() {
        return new_cap;
    }

    public double ratio() {
        return (new_cap*1.0)/((init_cap*1.0)*(init_cap*1.0));
    }

    @Override
    public String toString() {
        return getInit_cap() + " " + getNew_cap();
    }
}
