import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {

        List<String> eposter = new ArrayList<>();
        try{
            eposter = Files.readAllLines(Path.of("src/epost.txt"))  ;
        }catch(Exception a){
            System.out.println("Fel på meddelande " + a);
        }
        System.out.println("Innan:");
        
        for (String epost : eposter) {
            System.out.println(epost);
        }
        System.out.println("Antal: " + eposter.size());
        
        Set<String> filtrerad = new HashSet<>();
        filtrerad.addAll(eposter);

        System.out.println("Efter:");
        for (String string : filtrerad) {
            System.out.println(string);
        }
        System.out.println("Antal: " + filtrerad.size());

    }
}
