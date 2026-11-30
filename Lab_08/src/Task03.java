import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Task03 {
    public static void main(String[] args) throws FileNotFoundException {
        File file = new File("Students.csv");
        Scanner fr = new Scanner(file);
        while (fr.hasNextLine()) {
            String line = fr.nextLine();
            System.out.println(line);
        }
        fr.close();
    }
}
