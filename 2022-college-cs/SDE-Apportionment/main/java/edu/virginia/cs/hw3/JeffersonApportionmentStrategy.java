package edu.virginia.cs.hw3;

import java.util.List;

public class JeffersonApportionmentStrategy extends SharedApportionmentStrategy{

    @Override
    public Apportionment getApportionment(List<State> stateList, int representatives) {
        initializeFields(stateList, representatives);
        divisor = getDivisor();
        decimalApportionment = getDecimalApportionment();
        return getIntegerApportionment();
    }

    private Apportionment getIntegerApportionment() {
        apportionment = getInitialApportionment();
        apportionment = executeDivisorAdjustment();
        return apportionment;
    }

    private Apportionment executeDivisorAdjustment(){
        double newDivisor = divisor;
        double divisorAdjustmentAmount = divisor*0.04; // initial adjustment amount is 4%
        int repsLeft = getRepsLeftToAllocate();
        boolean decreasing = true; // if the divisor amount needs to decrease
        if(repsLeft<0) decreasing = false;

        while(repsLeft!=0) {
            if(repsLeft>0){
                //divisor is too high so decrease it
                if(!decreasing){
                    divisorAdjustmentAmount/=2;
                }
                decreasing=true;
                newDivisor-=divisorAdjustmentAmount;
            }else{
                //divisor is too low so increase it
                if(decreasing){
                    divisorAdjustmentAmount/=2;
                }
                decreasing=false;
                newDivisor+=divisorAdjustmentAmount;
            }
            DecimalApportionment testDecimalApportionment = getDecimalApportionment(newDivisor);
            Apportionment testApportionment = testDecimalApportionment.getRoundedDownApportionment();
            repsLeft = getRepsLeftToAllocate(testApportionment);
        }
        divisor = newDivisor;
        DecimalApportionment finalDecimalApportionment = getDecimalApportionment(divisor);
        Apportionment finalApportionment = finalDecimalApportionment.getRoundedDownApportionment();
        return finalApportionment;
    }

    private Apportionment getInitialApportionment() {
        return decimalApportionment.getRoundedDownApportionment();
    }



}
