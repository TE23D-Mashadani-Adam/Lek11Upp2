import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        List<String> eposter = new ArrayList<>();
        List<String> bannlista = new ArrayList<>();
        List<String> vipsLista = new ArrayList<>();
        List<String> volontärerLista = new ArrayList<>();
        try{
            eposter = Files.readAllLines(Path.of("src/epost.txt"));
            bannlista = Files.readAllLines(Path.of("src/bannLista.txt"));
            vipsLista = Files.readAllLines(Path.of("src/vips.txt"));
            volontärerLista = Files.readAllLines(Path.of("src/volontärer.txt"));
        }catch(Exception a){
            System.out.println("Fel på meddelande " + a);
        }

 /*        System.out.println("Skriv in din email adress");
        String userEmail = scanner.nextLine();
        scanner.nextLine();

        Set<String> bannlistaSet = new HashSet<>();
        bannlistaSet.addAll(bannlista);

        if (bannlistaSet.contains(userEmail)) {
            System.out.println("Du finns med på bann listan");
        }else{
            eposter.add(userEmail);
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
*/

        Set<String> vips_set = new HashSet<>();
        Set<String> volontärer_set = new HashSet<>();
        Set<String> superVolontärer = new HashSet<>();

        vips_set.addAll(vipsLista);
        volontärer_set.addAll(volontärerLista);
        
        volontärer_set.retainAll(vips_set);

        superVolontärer.addAll(volontärer_set);
        

        for (String string : superVolontärer) {
            System.out.println(string);
        }

    }
}
