import static org.junit.Assert.*;

import java.util.List;
import java.util.ArrayList;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

/**
 * To test the MovieScript class
 * @author HannamEC21
 * @version 9.5.19
 *
 */
public class MovieScriptTest {

    private static final double ERROR = 0.01;
    private final String
    wORD1 = "AAA AAA AAA AAA", 
    wORD2 = "BBB BBB BBB", 
    wORD3 = "CCC CCC";
    private final int lENGTH = 2;
    private MovieScript movieA;

    /**
     * Prepares class for testing
     */
    @Before
    public void setUpMovie() {
        movieA = new MovieScript(wORD3);
        movieA.addLine(wORD1);
        movieA.addLine(wORD2);
    }

    /**
     * Clears class
     */
    @After 
    public void emptyMovie() {
        movieA = null;
    }

    /**
     * tests getTitle method
     */
    @Test
    public void testGetTitle() {
        assertEquals(wORD3, movieA.getTitle());
    }
    
    /**
     * Test controbjuerg
     */
    @Test
    public void testMovieScript() {
        MovieScript med = new MovieScript("Dog");
        List<String> list = new ArrayList<String>();
        list.add("d");
        MovieScript med2 = new MovieScript("Dogma", list);
        assertEquals("Dog", med.getTitle());
        assertEquals("Dogma", med2.getTitle());
        assertEquals("d", med2.getLine(0));
    }

    /**
     * tests setTitle
     */
    @Test
    public void testSetTitle() {
        movieA.setTitle("NewMovieA");
        assertEquals("NewMovieA", movieA.getTitle());
    }

    /**
     * tests getLine
     */
    @Test (expected = IndexOutOfBoundsException.class )
    public void testGetLine() {
        assertEquals(wORD2, movieA.getLine(1));
        assertEquals(wORD3, movieA.getLine(10));
    }

    /**
     * tests addLine with adding line at end
     */
    @Test
    public void testAddLine() {
        movieA.addLine("CCC");
        assertEquals("CCC", movieA.getLine(2));
    }

    /**
     * tests addLine with specific index
     */
    @Test (expected = IndexOutOfBoundsException.class)
    public void testAddLine2() {
        movieA.addLine(1, "B2B");
        assertEquals("B2B", movieA.getLine(1));
        movieA.addLine(5, "electric");
        movieA.addLine(-1, "statis");
    }

    /**
     * tests remove line and its exception
     */
    @Test(expected = IndexOutOfBoundsException.class)
    public void testRemoveLine() {
        assertEquals(wORD1, movieA.removeLine(0));
        assertEquals(wORD2, movieA.removeLine(0));
        movieA.removeLine(0);
        movieA.removeLine(20);
        movieA.removeLine(-20);
    }

    /**
     * tests getLineCount
     */
    @Test
    public void testGetLineCount() {
        assertEquals(lENGTH, movieA.getLineCount());
    }

    /**
     * ghsghgrhtr
     */
    @Test 
    public void testGetWordsInLine() {
        assertEquals(wORD1.split(" ").length, movieA.getWordsInLine(0));
    }

    /**
     * tests getAverageWordsPerLine
     */
    @Test
    public void testGetAverageWordsPerLine() {
        assertEquals(3.5, movieA.getAverageWordsPerLine(), ERROR);
        movieA = new MovieScript("String");
        assertEquals(0.0, movieA.getAverageWordsPerLine(), ERROR);
    }

    /**
     * Tests toString
     */
    @Test
    public void testToString() {
        assertEquals(wORD1 + "\n" + wORD2, movieA.toString());
        movieA = new MovieScript("string");
        assertEquals("Empty", movieA.toString());
    }


}