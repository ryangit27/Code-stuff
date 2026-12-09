package Das;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        ArrayList<String> fileData = getFileData("Das/sample.txt");
        int answer = 0;
        for (int i = 0; i < fileData.size(); i++) {
            answer += getWage(fileData.get(i));
        }
        System.out.println(answer);

    }

    public static int getWage(String data) {
        int wage = 0;
        for (int i=0; i<data.length();i++) {
            int easy = Integer.parseInt(data.substring(i,i+1));
            if (i<2 || i>9) {
                if (easy != 0) {
                    wage+=2*easy;
                    wage+=40;
                }
            } else {
                wage+=20;
            }
        }
        
	  return wage;
    }

    public static ArrayList<String> getFileData(String fileName) {
        ArrayList<String> fileData = new ArrayList<String>();
        try {
            File f = new File(fileName);
            Scanner s = new Scanner(f);
            while (s.hasNextLine()) {
                String line = s.nextLine();
                if (!line.equals(""))
                    fileData.add(line);
            }
            return fileData;
        } catch (FileNotFoundException e) {
            return fileData;
        }
    }
}


