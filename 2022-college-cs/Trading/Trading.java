public class Trading {

    public static double findClosest(Coordinate[] c) {
        AdvancedSorts.mergeSort(c, true);
        double low = closestPoints(c, 0, c.length);
        //System.out.println("Low: " + low);
        AdvancedSorts.mergeSort(c, false);
        double strip = closestPoints(c, 3*c.length/5, 4*c.length/5);
        //System.out.println("Strip: " + strip);
        return strip < low ? strip : low;
    }

    private static double closestPoints(Coordinate[] c, int start, int end) {
        if (end - start <= 7) {
            return direct(c,start, end);
        }
        int mid = (start + end)/2;
        double left = closestPoints(c, start, mid);
        double right = closestPoints(c, mid, end);
        return left <= right ? left : right;
    }

    private static double direct(Coordinate[] c, int s, int e) {
        double low = Double.MAX_VALUE;
        for (int i = s; i < e; i++ ) {
            for (int j = i; j < e; j++) {
                if (c[j].distanceTo(c[i]) <= low && i != j) {
                    low = c[j].distanceTo(c[i]);
                }
            }
        }
        //System.out.println("Direct: " + low);
        return low;
    }
}
