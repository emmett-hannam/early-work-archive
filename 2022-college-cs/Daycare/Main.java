import java.util.Scanner;

public class Main {
    private static Scanner scan;
    private static Room[] rooms;

    public static void main(String[] args) {
        prep();
        cyclePrep();
    }
    public static void prep(){
        scan = new Scanner(System.in);
    }

    public static void cyclePrep() {
        for (int i = 0; i < 2; i++) {
            cycle();
            sort();
            System.out.println(algorithm());
        }
    }

    private static int algorithm() {
        return BabyCare.spaceNeeded(rooms);
    }

    public static void cycle() {
        int n_rooms = scan.nextInt();
        rooms = new Room[n_rooms];
        for (int i = 0; i < n_rooms; i++) {
            rooms[i] = new Room(scan.nextInt(), scan.nextInt());
        }
    }

    public static void sort() {
        AdvancedSorts.mergeSort(rooms, true);
        //AdvancedSorts.mergeSort(rooms, false);
        //sout();
    }

    public static void sout() {
        for (int i = 0; i < rooms.length; i++) {
            System.out.println(rooms[i]);
        }
    }
}
