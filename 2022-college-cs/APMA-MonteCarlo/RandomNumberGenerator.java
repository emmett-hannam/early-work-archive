public class RandomNumberGenerator {

    private long x, a, c, k;

    public RandomNumberGenerator(long x_int, long a, long c, long k) {
        this.x = x_int;
        this.a = a;
        this.c = c;
        this.k = k;
        //cycle();
    }

    public double generateRandomNumber() {
        this.x = (a*x+c)%k;
        return ((double)x)/(k);
    }


}
