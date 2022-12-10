import edu.virginia.cs.hw3.ArgumentsHandler;
import org.junit.jupiter.api.*;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;


public class ArgumentsHandlerTest {
    @Test
    public void testReadArgumentsInput3(){
        List<String> testInput = new ArrayList<String>();
        testInput.add("C://Users//alexs//IdeaProjects//hw3-rym4hc-wmk7fe-uhg2nv//1990census.csv");
        testInput.add("--format");
        testInput.add("benefit");
        testInput.add("--algorithm");
        testInput.add("jefferson");
        testInput.add("--reps");
        testInput.add("500");
        ArgumentsHandler tester = new ArgumentsHandler(testInput);
        String[] returnInput = tester.readArguments();
        String[] check = new String[3];
        check[0] = "500";
        check[1] = "benefit";
        check[2] = "jefferson";
        for(int i=0; i<3; i++) {
            assertEquals(check[i], returnInput[i]);
        }
    }

    @Test
    public void testReadArgumentsShortFlag(){
        List<String> testInput = new ArrayList<String>();
        testInput.add("C://Users//alexs//IdeaProjects//hw3-rym4hc-wmk7fe-uhg2nv//1990census.csv");
        testInput.add("-far");
        testInput.add("benefit");
        testInput.add("jefferson");
        testInput.add("500");
        ArgumentsHandler tester = new ArgumentsHandler(testInput);
        String[] returnInput = tester.readArguments();
        String[] check = new String[3];
        check[0] = "500";
        check[1] = "benefit";
        check[2] = "jefferson";
        for(int i=0; i<3; i++) {
            assertEquals(check[i], returnInput[i]);
        }
        System.out.println(testInput);
    }


}

