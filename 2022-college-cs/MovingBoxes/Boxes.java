public class Boxes {

    public static int calculateCheapest(int tot, int carry, int one, int half) {
        if (tot <= carry) {
            return 0;
        }
        else if (tot/2 >= carry) {
            return half + calculateCheapest(tot/2, carry, one, half);
        }
        else {
            return one + calculateCheapest(tot-1, carry, one, half);
        }
    }

}
