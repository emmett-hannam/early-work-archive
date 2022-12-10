package edu.virginia.cs.hw3;

import java.util.*;

public class HuntingtonHillApportionmentStrategy extends SharedApportionmentStrategy {
    double[] priority;
    List<State> states;
    Apportionment apportionment;
    int[] n;
    int remRep;
    @Override
    public Apportionment getApportionment(List<State> stateList, int representatives) {
        setUp(stateList, representatives);
        setUpList(stateList);
        highestPriortyApportionment(stateList);
        return apportionment;
    }

    public void setUp(List<State> stateList, int representatives) {
        if (representatives < stateList.size()) {
            throw new RuntimeException("Representatives must be equal to or greater than the number of states when " +
                    "using Huntington Algorithm");
        }
        remRep = representatives;
        apportionment = new Apportionment();
        states = stateList;
        priority = new double[stateList.size()];
        n = new int[stateList.size()];
    }

    public void setUpList(List<State> stateList) {
        for (int i = 0; i < stateList.size(); i++) {
            apportionment.addRepresentativesToState(stateList.get(i), 1);
            priority[i] = calcPriority(stateList.get(i).getPopulation(), 1);
            n[i] = 1;
            remRep--;
        }
    }

    public void highestPriortyApportionment(List<State> stateList) {
        int k = 0;
        while (remRep > 0) {
            k = highPri();
            n[k]++;
            remRep--;
            apportionment.addRepresentativesToState(stateList.get(k), 1);
            priority[k] = calcPriority(stateList.get(k).getPopulation(), n[k]);
        }
    }

    public int highPri() {
        double prior = 0;
        int index = 0;
        for (int i = 0; i < n.length; i++) {
            if (priority[i] > prior) {
                prior = priority[i];
                index = i;
            }
        }
        return index;
    }

    public double calcPriority(int pop, int n) {
        return ((double)pop)/(Math.sqrt((double)(n*(n+1))));
    }
}