package edu.virginia.cs.hw3;

public class StateReaderFactory {
    StateReader getStateReader(String filename){
        if(filename.toLowerCase().endsWith(".csv")){
            return new CSVStateReader(filename);
        }
        if(filename.toLowerCase().endsWith(".xlsx")){
            return new ExcelStateReader(filename);
        }
        throw new IllegalArgumentException("Error: invalid file type. Try using a .csv or .xlsx file");
    }
}
