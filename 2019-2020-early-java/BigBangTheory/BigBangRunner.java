import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class BigBangRunner {

	public static void main( String [] args ) {
		//Read the file into a String
		String data = readFile("./Big Bang Theory.json");
		
		//Build a Gson object		
		Gson g = new Gson();
		
		//Have Gson convert the String into objects
		BigBang tv = g.fromJson( data, BigBang.class);
				
		//Print the Objects to see what is in them
		System.out.println(tv);
	}
	
	private static String readFile(String filePath) {
        String content = "";
        try {
            content = new String ( Files.readAllBytes( Paths.get(filePath) ) );
        } 
        catch (IOException e) {
            e.printStackTrace();
        } 
        return content;
    }
}
