import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Main {

public static void Main(String[] args) {
	try {
         File file = new File("Hello.txt");
         Scanner sc = new Scanner(file);

         while(sc.hasNextLine()) {
            String line = sc.nextLine();
            System.out.println(line);
         }
      } catch (FileNotFoundException e) {
      }

   }

}