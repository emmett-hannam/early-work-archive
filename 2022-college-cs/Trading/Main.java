import java.util.Scanner;

public class Main {
    private static Scanner scan;
    private static Coordinate[] points;

    public static void main(String[] args) {
        prep();
        run();
        close();
    }

    public static void prep() {scan = new Scanner(System.in);}
    public static void close() {scan.close();}
    public static void run() {
        int n_points = scan.nextInt();
        while (n_points > 0) {
            cycle(n_points);
            n_points = scan.nextInt();
        }
    }
    public static void cycle(int n) {
        points = new Coordinate[n];
        for (int i = 0; i < n; i++) {points[i] = new Coordinate(scan.nextDouble(), scan.nextDouble());}
        double temp = Trading.findClosest(points);
        if ( temp > 10000) {System.out.println("infinity"); }
        else {
            System.out.println(format(temp));
        }
    }


    public static void runPractice() {
        System.out.println("Practice Makes Perfect");
        System.out.println("Input: N points, Left & Right Bound, and Cycles");

        int n = scan.nextInt();
        int n_points = scan.nextInt();
        double left = scan.nextDouble();
        double right = scan.nextDouble();

        while (n > 0) {
            cyclePractice(n_points, left, right);
            n--;
        }
    }

    public static void cyclePractice(int n, double left, double right) {
        points = CoordinateGenerator.getGraph(n, left, right);

        double temp = Trading.findClosest(points);

        if (temp > 10000) {System.out.println("infinity");}
        else {System.out.println(format(temp));}
    }

    public static String format(double d) {
        int j = (int)(d*100000.0);
        if ( j % 10 >= 5) {
            j+=10;
            j/=10;
        }
        else {
            j/=10;
        }
        String s = "";
        d = j;
        if (d%10 == 0) {
            s += "0";
            d/= 10.0;
            if (d%10 == 0) {
                s += 0;
                d/= 10.0;
                if (d%10 == 0) {
                    s += 0;
                    d/= 100.0;
                }
                else {
                    d/= 100;
                }
            }
            else {
                d/=1000.0;
            }
            return d + s;
        }
        else {
            d/= 10000.0;
            return d + "";
        }
    }
}
