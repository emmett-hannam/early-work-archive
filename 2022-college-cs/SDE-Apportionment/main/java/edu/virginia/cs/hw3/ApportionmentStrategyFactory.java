package edu.virginia.cs.hw3;

public class ApportionmentStrategyFactory {
    ApportionmentStrategy getStrategy(String algorithmName){
        algorithmName = algorithmName.toLowerCase();
        switch (algorithmName) {
            case "huntington":
            case "":
                return new HuntingtonHillApportionmentStrategy();
            case "hamilton":
                return new HamiltonApportionmentStrategy();
            case "jefferson":
                return new JeffersonApportionmentStrategy();
        }
        throw new IllegalArgumentException("Error: apportionment method does not match expected apportionment types." +
                " Try 'huntington', 'hamilton', or 'jefferson'.");
    }
}
