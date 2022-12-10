import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    private static Scanner scan;
    private static int iterations;
    private static Box[] boxes;

    public static void main(String[] args) {
        prep();
        cycles();
        sort();
    }

    private static void prep() {
        scan = new Scanner(System.in);
        iterations = scan.nextInt();
    }

    private static void cycles() {
        for (int i = 1; i <= iterations; i++) {
            System.out.println("Case " + i);
            iterate();
            sort();
            print();
        }
        scan.close();
    }

    private static void iterate() {
        int total = scan.nextInt();
        int carry = scan.nextInt();
        int n = scan.nextInt();
        boxes = new Box[n];

        String s = "";
        int one = 0;
        int half = 0;

        for (int i = 0; i < n; i++) {
            s = scan.next();
            one = scan.nextInt();
            half = scan.nextInt();
            boxes[i] = new Box(s, box(total, carry, one, half));
        }
    }
    private static int box(int tot, int carry, int one, int half) {return Boxes.calculateCheapest(tot, carry, one, half);}
    private static void sort() {
        AdvancedSorts.mergeSort(boxes, true);
        AdvancedSorts.mergeSort(boxes, false);
    }
    private static void print() {for (int i = 0; i < boxes.length; i++) {System.out.println(boxes[i]);}}
}
