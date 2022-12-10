public class CallCycle {

    public static double callCycle(RandomNumberGenerator rg) {
        return callCycle(1, 0, rg);
    }

    private static double callCycle(int iteration, double timePast, RandomNumberGenerator rg) {
        if (iteration > 4) {
            return timePast;
        }
        double time = timePast;
        time += 6;
        double prob = rg.generateRandomNumber();
        if (prob <= 0.2) {
            time += 3.0;
            time += 1.0;
            return callCycle(iteration+1, time, rg);
        }
        else if (prob <= 0.5) {
            time += 25.0;
            time += 1.0;
            return callCycle(iteration+1, time, rg);
        }
        else {
            double x = RandomVariableGenerator.continuousGenerator(rg.generateRandomNumber());
            if ( x > 25 ) {
                time += 25.0;
                time += 1;
                return callCycle(iteration+1, time, rg);
            }
            else {
                time += x;
                return time;
            }
        }
    }
}
