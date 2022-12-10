public class CoordinateGenerator {
    private static int n_coordinates, left_bound, right_bound;

    public static Coordinate[] getGraph(int n, double l, double r) {
        Coordinate[] coordinates = new Coordinate[n];
        for (int i = 0; i < n; i++) {
            coordinates[i] = coGen(l,r);
        }
        return coordinates;
    }

    private static Coordinate coGen(double l, double r) {
        double x = (r-l)*(Math.random()) + l;
        double y = (r-l)*(Math.random()) + l;
        return new Coordinate(x,y);
    }

}
