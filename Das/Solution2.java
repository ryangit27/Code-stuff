package Das;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Solution2 {
    public static void main(String[] args) {
        String stuff = "";
        for (int i = 0; i < 1000; i++) {
            for (int e = 0; e < 12; e ++) {
                stuff+=(int) (Math.random()*10);
            }
            stuff+="\n";
        }
        try {
            File myfile = new File("input.txt");
            if (myfile.createNewFile()) {
                FileWriter writer = new FileWriter("input.txt");
                writer.write(stuff);
                writer.close();
            } else {
                System.out.println("no can do, file already exists.");
            }
        } catch (IOException e) {
        System.out.println("An error occurred.");
        e.printStackTrace(); // Print error details
        }
    }
}
