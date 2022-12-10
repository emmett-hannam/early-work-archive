import java.util.Arrays;

public class Main {
    static double[] tests;
    static double tot;
    static RandomNumberGenerator rg;
    static final long K = 131072;
    static int[] compTests;

    public static void main(String[] args) {
        initialize();
        cycle();
        show();
    }

    public static void show() {
        Arrays.sort(tests);
        for (int i = 3; i < tests.length; i+=4) {
            System.out.println((i-2) + ": " + tests[i-3] + "\t" + ((i-1) + ": " + tests[i-2])
                               + "\t" + (i) + ": " + tests[i-1] + "\t" + ((i+1) + ": " + tests[i]) );

        }
        System.out.println("Q1: " + tests[tests.length/4]);
        System.out.println("Median: " + tests[tests.length/2]);
        System.out.println("Mean: " + tot/1000.0);
        System.out.println("Q3: " + tests[3*tests.length/4]);
        outShow();
    }

    public static void outShow() {
        System.out.println(formatDec(findProb(15)/1000.0) + " P[w<=15]");
        System.out.println(formatDec(findProb(20)/1000.0) + " P[w<=20]");
        System.out.println(formatDec(findProb(30)/1000.0) + " P[w<=30]");
        System.out.println(formatDec(1 - findProb(40)/1000.0) + " 1-P[w<=40]");

        System.out.println(formatDec(1 - findProb(70)/1000.0) + " 1-P[w<=70]");
        System.out.println(formatDec(1 - findProb(90)/1000.0) + " 1-P[w<=90]");
        System.out.println(formatDec(1 - findProb(120)/1000.0) + " 1-P[w<=120]");
    }

    public static double formatDec(double d) {
        int i = (int)(d*10000);
        if (i%10 >= 5) {
            i += 10;
        }
        i/=10;
        d = ((double)i)/1000;
        return d;
    }

    public static int findProb(double d) {
        for (int i = tests.length-1; i >= 0; i--) {
            if (tests[i] <= d) {
                return i;
            }
        }
        return -1;
    }

    public static void cycle() {
        for (int i = 0 ; i < tests.length; i++) {
            tests[i] = CallCycle.callCycle(rg);
            tot += tests[i];
        }
    }

    public static void initialize() {
        tot = 0.0;
        tests = new double[1000];
        rg = new RandomNumberGenerator(1000, 24693, 3517, K);
    }
}
