import java.util.ArrayList;
import java.util.List;

/**
 * 
 * This class holds a list of lines for a movie script
 * and the title of that script.
 * 
 * @author HannamEC21
 * @version 9.11.19
 */
public class MovieScript {

    private String title;
    private List<String> lines;

    /**
     * Constructor of movie script that default initializes the 
     * lines array.
     * @param title of script
     */
    public MovieScript( String title ) {
        this.title = title;
        lines = new ArrayList<String>();
    }

    /**
     *  Note to self, do copy directly
     *  Constructor that sets title and list to certain values
     * @param title of script
     * @param lines is an array of lines
     */
    public MovieScript( String title, List<String> lines) {
        this.title = title;
        lines = new ArrayList<String>();
        for ( int a = 0; a < lines.size(); a++ ) {
            this.lines.add(a, lines.get(a));
        }
    }

    /**
     * Gets title
     * @return the title of the movie script
     */
    public String getTitle() {
        return title;
    }

    /**
     * sets title to another string
     * @param title to be set to
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Gets line at index
     * @param index of line in list
     * @return line in that index
     */
    public String getLine( int index ) {
        return lines.get(index);
    }

    /**
     * Add line
     * @param line added to end of script
     */
    public void addLine( String line ) {
        lines.add(line);
    }

    /**
     * Add line to specific position in array
     * @param index to add line at
     * @param line is a string
     */
    public void addLine( int index, String line ) {
        lines.add(index, line);
    }

    /**
     * Removes line at index
     * @param index of line to be removed
     * @return line removed
     */
    public String removeLine( int index ) {
        String line = lines.get(index);
        lines.remove(index);
        return line;
    }

    /**
     * Gets script list length
     * @return amount of lines
     */
    public int getLineCount() {
        return lines.size();
    }

    /**
     * Gets amount of words in that line 
     * @param index of line in script to return word amount
     * @return amount of words
     */
    public int getWordsInLine( int index ) {
        return lines.get(index).split("\\s+").length;
    }

    /**
     * gets average word
     * @return average amount of words per line
     */
    public double getAverageWordsPerLine() {
        if ( lines.size() == 0 ) {
            return 0.0;
        }
        else {
            double avg = 0.0;
            for ( int a = 0; a < lines.size(); a++ ) {
                avg += getWordsInLine(a);
            }
            return avg / lines.size();
        }
    }

    /**
     * @return whole script
     */
    public String toString() {
        if ( lines.size() == 0 ) {
            return "Empty";
        }
        else {
            String script = "";
            for ( int a = 0; a < lines.size(); a++ ) {
                if ( a != lines.size() - 1 ) {
                    script += lines.get(a) + "\n";
                }
                else {
                    script += lines.get(a);
                }
            }
            return script;
        }
    }
}
