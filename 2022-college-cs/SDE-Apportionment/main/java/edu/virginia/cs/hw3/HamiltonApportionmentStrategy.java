package edu.virginia.cs.hw3;

import java.util.*;

public class HamiltonApportionmentStrategy extends SharedApportionmentStrategy{

    @Override
    public Apportionment getApportionment(List<State> stateList, int representatives) {
        initializeFields(stateList, representatives);
        divisor = getDivisor();
        decimalApportionment = getDecimalApportionment();
        return getIntegerApportionment();
    }

    private Apportionment getIntegerApportionment() {
        apportionment = getFirstPassApportionment();
        executeSecondPassApportionment();
        return apportionment;
    }

    private Apportionment getFirstPassApportionment() {
        return decimalApportionment.getRoundedDownApportionment();
    }

    private void executeSecondPassApportionment() {
        int repsLeftToAllocate = getRepsLeftToAllocate();
        Map<State, Double> remainderMap = decimalApportionment.getRemainderMap();
        remainderMap.entrySet().stream()
                .sorted((e1, e2) -> (Double.compare(e2.getValue(), e1.getValue())))
                .limit(repsLeftToAllocate)
                .map(Map.Entry::getKey)
                .forEach(state -> apportionment.addRepresentativesToState(state, 1));
    }




}
