package edu.virginia.cs.hw3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RelativeBenefitFormat extends ApportionmentFormat{
    ArrayList<Double> benzos;
    ArrayList<State> states;
    double tot_pop, rep, divisor;

    public RelativeBenefitFormat() {
        benzos = new ArrayList<>();
        states = new ArrayList<>();
    }

    public void format(Apportionment apportionment) {
        makeFormatMap(apportionment);
        sortStatesByBenefits();
    }

    public String presentLine(String state, int pre, double benzo) {
       double benz = endRound(benzo);
        if (benz > 0) {
            return state + " - " + pre + " - +" + benz;
        }
        else {
            return state + " - " + pre + " - " + benz;
        }
    }

    public void sortStatesByBenefits() {
        int index_low = 0;
        double high = Double.MIN_VALUE;
        for (int i = 0; i < states.size(); i++) {
            high = benzos.get(i);
            for (int j = i; j < states.size(); j++) {
                    if (benzos.get(j) >= high) {
                        index_low = j;
                        high = benzos.get(j);
                    }
            }
            swap(i, index_low);
        }
    }

    public void swap(int i, int j) {
        double temp_double = benzos.get(i);
        benzos.set(i, benzos.get(j));
        benzos.set(j, temp_double);

        State temp_state = states.get(i);
        states.set(i, states.get(j));
        states.set(j, temp_state);
    }

    public void makeFormatMap(Apportionment apportionment) {
        double d = 0.0;
        for (Map.Entry<State, Integer> entry : apportionment.apportionmentMap.entrySet()) {
            d = entry.getKey().getPopulation();
            benzos.add(d);
            states.add(entry.getKey());
            tot_pop += entry.getKey().getPopulation();
            rep += entry.getValue();
        }
        divisor = tot_pop/rep;
        for (int i = 0; i < states.size(); i++) {
            d = apportionment.apportionmentMap.get(states.get(i)) - (benzos.get(i)/divisor);
            benzos.set(i, (double)startRound((d)));
        }
    }

    public int startRound(double d1) {
        double d = d1;
        d *= 10000.0;
        int j = Math.abs((int)d)%10;
        d/= 10;
        if (j >= 5 && d > 0) {
            d+= 1.00000;
        }
        else if (j >= 5 && d < 0) {
            d-= 1.000000;
        }
        return (int)d;
    }
    public double endRound(double d) {
        d = d/1000.0;
        return d;
    }


    @Override
    public String getApportionmentString(Apportionment apportionment) {
        String s = "";
        format(apportionment);
        for (int i = 0; i < states.size(); i++) {
            s += presentLine(states.get(i).getName(), apportionment.apportionmentMap.get(states.get(i)), benzos.get(i));
            s += "\n";
        }
        return s;
    }
}
