package edu.virginia.cs.hw3;

import java.util.List;

public abstract class SharedApportionmentStrategy extends ApportionmentStrategy{

    protected List<State> stateList;
    protected int targetRepresentatives;
    protected double divisor;
    protected DecimalApportionment decimalApportionment;
    protected Apportionment apportionment;

    protected void initializeFields(List<State> stateList, int representatives) {
        this.stateList = stateList;
        targetRepresentatives = representatives;
    }

    protected double getDivisor() {
        int totalPopulation = getTotalPopulation();
        return (double) totalPopulation / targetRepresentatives;
    }

    protected int getTotalPopulation() {
        int totalPopulation = 0;
        for (State state : stateList) {
            totalPopulation += state.getPopulation();
        }
        return totalPopulation;
    }

    protected DecimalApportionment getDecimalApportionment() {
        DecimalApportionment decimalApportionment = new DecimalApportionment();
        for (State state : stateList) {
            double decimalRepresentatives = state.getPopulation() / divisor;
            decimalApportionment.setDecimalApportionmentForState(state, decimalRepresentatives);
        }
        return decimalApportionment;
    }

    protected DecimalApportionment getDecimalApportionment(double tempDivisor) {
        DecimalApportionment decimalApportionment = new DecimalApportionment();
        for (State state : stateList) {
            double decimalRepresentatives = state.getPopulation() / tempDivisor;
            decimalApportionment.setDecimalApportionmentForState(state, decimalRepresentatives);
        }
        return decimalApportionment;
    }

    protected int getRepsLeftToAllocate() {
        int allocatedRepresentatives = apportionment.getAllocatedRepresentatives();
        return targetRepresentatives - allocatedRepresentatives;
    }

    protected int getRepsLeftToAllocate(Apportionment app) {
        int allocatedRepresentatives = app.getAllocatedRepresentatives();
        return targetRepresentatives - allocatedRepresentatives;
    }


}
