public class BabyCare {
    static Room[] rooms;

    public static int spaceNeeded(Room[] r) {
        rooms = r;
        return determine();
    }

    private static int determine() {
        int space = 0, temp, x_space = 0;
        for (int i = 0; i < rooms.length; i++) {
            temp = x_space + space - rooms[i].getInit_cap();
            if (temp < 0) {
                space -= temp;
            }
            x_space += rooms[i].getNew_cap() - rooms[i].getInit_cap();
        }
        return space;
    }
}
