public class Coordinate {
    private double x, y;
    public Coordinate(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() {return x;}
    public double getY() {return y;}
    public double compareToX(Coordinate c) {return this.getX() - c.getX();}
    public double compareToY(Coordinate c) {return this.getY() - c.getY();}
    public double distanceTo(Coordinate c) {
        double xdiff = Math.pow(this.getX()-c.getX(),2);
        double ydiff = Math.pow(this.getY()-c.getY(),2);
        return Math.sqrt(xdiff+ydiff);
    }
    public String toString() {
        return "[" + this.getX() + "," + this.getY() + "]";
    }
}
