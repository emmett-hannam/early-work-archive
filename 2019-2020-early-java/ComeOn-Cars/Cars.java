import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import com.google.gson.Gson;

public class Cars {

    public static void main(String[] args) {
        String carsF = readFile("./src/Make.json");
        Gson g = new Gson();
        Maka car = g.fromJson(carsF, Maka.class );
        System.out.println(car);
    }
    private static String readFile(String filePath) {
        String words = "";
        try {
            words = new String ( Files.readAllBytes( Paths.get(filePath) ) );
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return words;
    }
}
