package edu.virginia.cs.hw3;

public class ApportionmentFormatFactory {
    ApportionmentFormat getApportionmentFormat(String formatName){
        formatName = formatName.toLowerCase();
        switch(formatName){
            case "alpha":
            case "":
                return new AlphabeticalApportionmentFormat();
            case "benefit":
                return new RelativeBenefitFormat();
        }
        throw new IllegalArgumentException("Error: invalid format type. Try 'alpha' or 'benefit' formats.");
    }
}
