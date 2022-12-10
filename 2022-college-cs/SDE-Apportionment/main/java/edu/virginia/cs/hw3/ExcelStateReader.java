package edu.virginia.cs.hw3;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ExcelStateReader extends StateReader{
    private String filename;
    static private Iterator<Row> rowIterator;
    static private Row row;

    public ExcelStateReader(String filename) {
        if (!filename.toLowerCase().endsWith(".xlsx")) {
            throw new IllegalArgumentException("Error: cannot open non xlsx file " + filename);
        }
        this.filename = filename;
    }

    @Override
    public void readStates() {
        try {
            createFileInputStream();
            iterateRows();
            handleRowData();
        }
        catch(FileNotFoundException e){
            throw new RuntimeException("ERROR: The inputted Excel File " + filename + " cannot be found");
        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // URL: https://sde-coursepack.github.io/modules/collaboration/Example-Gradle-With-Poi/
    // Description: This textbook was used to help read Excel files
    private void createFileInputStream() throws IOException {
        FileInputStream inputStream = new FileInputStream(new File(filename));
        XSSFWorkbook workbook = new XSSFWorkbook(inputStream);
        XSSFSheet sheet = workbook.getSheetAt(0);
        rowIterator = sheet.iterator();
    }

    // URL:  https://howtodoinjava.com/java/library/readingwriting-excel-files-in-java-poi-tutorial/#4-reading
    // -an-excel-file
    // Description: this website was used to help clarify how to read Excel files
    private void iterateRows() {
        String stateName;
        int statePop;
        ListIterator<State> it;
        if (rowIterator.hasNext()) {
            rowIterator.next();
        }
        while (rowIterator.hasNext()) {
            row = rowIterator.next();
            try {
                stateList.add(handleRowData());
            } catch (NullPointerException ignored) {
            }
        }
    }

    private State handleRowData() {
        String stateName = "";
        int statePop = -15;
        int counter = 0;
        if (row.getCell(0).getCellType().compareTo(CellType.STRING) == 0) {
            stateName = row.getCell(0).getStringCellValue();
            counter += 1;
        }
        if (row.getCell(1).getCellType().compareTo(CellType.NUMERIC) == 0) {
            statePop = (int) row.getCell(1).getNumericCellValue();
            counter += 1;
        }
        if (counter == 2){
            return new State(stateName, statePop);
         }
        else{
            return null;
        }
        }


//    public static void restOfCode(String filename, List<State> states) {
//        try {


    // i believe this should be caught somewhere else from csv reader structure
//            else{
//                System.out.println("ERROR: Input File is Empty.");
//                System.exit(0);
//            }

    //i believe sorting is done elsewhere
//            State currentState = new State(stateName, statePop);
//            it = stateList.listIterator();
//            while (it.hasNext()) {
//                if (currentState.getName().compareTo(it.next().getName()) < 0) {
//                    it.previous();
//                    break;
//                }
//            }


//            }
//        }
//        catch (FileNotFoundException e) {
//            throw new RuntimeException("Error: File " + filename + " not found");
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
//    }

}
