package edu.virginia.cs.hw3;

import java.util.*;
import java.io.*;

public class ArgumentsHandler {

    public static final int FILENAME_INDEX = 0;
    public static final int REPRESENTATIVES_INDEX = 1;
    private final List<String> arguments;
    private Configuration config;

    public ArgumentsHandler(List<String> arguments) {
        if (arguments.size() < 1) {
            throw new IllegalArgumentException("Error: No arguments were included at runtime. Arguments expected\n" +
                    "statePopulationFilename [number of representatives] [--hamilton]");
        }
        this.arguments = arguments;
    }

    public ArgumentsHandler(String[] args) {
        this(Arrays.asList(args));
    }

    public Configuration getConfiguration() {
        config = new Configuration();
        if(!filenameExists(arguments.get(FILENAME_INDEX))){
            throw new IllegalArgumentException("Error: inputted file cannot be located");
        }
        StateReaderFactory stateReader = new StateReaderFactory();
        config.setStateReader(stateReader.getStateReader(arguments.get(FILENAME_INDEX)));
        String[] args = readArguments();
        setRepresentativeCount(args[0]);
        ApportionmentFormatFactory apportionmentFormat = new ApportionmentFormatFactory();
        config.setApportionmentFormat(apportionmentFormat.getApportionmentFormat(args[1]));
        ApportionmentStrategyFactory apportionmentStrategy = new ApportionmentStrategyFactory();
        config.setApportionmentStrategy(apportionmentStrategy.getStrategy(args[2]));
        return config;
    }

    private void setRepresentativeCount(String reps){
        if(reps.equals("")){
            config.setRepresentatives(435);
        }
        else {
            try {
                int representativeCount = Integer.parseInt(reps);
                if (representativeCount <= 0) {
                    throw new IllegalArgumentException("Error: Invalid representative count : " + representativeCount + " - number must be positive");
                }
                config.setRepresentatives(representativeCount);
            } catch (NumberFormatException ignored) {
                config.setRepresentatives(435);
            }
        }
    }

    public String[] readArguments(){
        String[] args = new String[3];
        for(int i=0; i<3; i++){
            args[i] = "";
        }
        for(int i=1; i<arguments.size(); i++){
            if(arguments.get(i).startsWith("--")){
                switch (arguments.get(i)) {
                    case "--reps" -> {
                        args[0] = arguments.get(i + 1);
                    }
                    case "--format" -> {
                        args[1] = arguments.get(i + 1);
                    }
                    case "--algorithm" -> {
                        args[2] = arguments.get(i + 1);
                    }
                }
            }
            else if(arguments.get(i).startsWith("-")){
                int r = -1;
                int f = -1;
                int a = -1;
                if(arguments.get(i).contains("r")){
                    r = arguments.get(i).indexOf("r");
                }
                if(arguments.get(i).contains("f")){
                    f = arguments.get(i).indexOf("f");
                }
                if(arguments.get(i).contains("a")){
                    a = arguments.get(i).indexOf("a");
                }
                if(r>0){
                    args[0] = arguments.get(i+r);
                }
                if(f>0){
                    args[1] = arguments.get(i+f);
                }
                if(a>0){
                    args[2] = arguments.get(i+a);
                }
                return args;
            }
        }
        return args;
    }



//    private void setDefaultConfiguration() {
//        config = new Configuration();
//        config.setApportionmentStrategy(new HamiltonApportionmentStrategy());
//        config.setRepresentatives(435);
//        config.setApportionmentFormat(new AlphabeticalApportionmentFormat());
//    }

//    private void configureStateReader() {
//        String filename = arguments.get(FILENAME_INDEX);
//        setStateReaderFromFilename(filename);
//    }


//    private void checkForRepresentativeCount() {
//        if (arguments.size() < 2) {
//            return;
//        }
//        try {
//            int representativeCount = Integer.parseInt(arguments.get(REPRESENTATIVES_INDEX));
//            if (representativeCount <= 0) {
//                throw new IllegalArgumentException("Error: Invalid representative count : " + representativeCount + " - number must be positive");
//            }
//            config.setRepresentatives(representativeCount);
//        } catch (NumberFormatException ignored) {
//        }
//    }

    private boolean filenameExists(String filename) {
        File file = new File(filename);
        return file.exists();
    }

//    private void setStateReaderFromFilename(String filename) {
//        if (filename.toLowerCase().endsWith(".csv")) {
//            setConfigurationToCSVReader(filename);
//        } else if (filename.toLowerCase().endsWith(".xlsx")) {
//            setConfigurationToXLSXReader(filename);
//        } else {
//            throw new IllegalArgumentException("Error: invalid file type. The system currently supports:\n" +
//                    "\t.csv, .xlsx");
//        }
//    }

//
//    private void setConfigurationToCSVReader(String filename) {
//        config.setStateReader(new CSVStateReader(filename));
//    }
//
//    private void setConfigurationToXLSXReader(String filename) {
//        config.setStateReader(new ExcelStateReader(filename));
//    }

}
