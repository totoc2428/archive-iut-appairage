<<<<<<< HEAD:src/POO/Platform.java
package POO;
<<<<<<< HEAD
=======
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
 
>>>>>>> Anthony:src/Platform.java
=======

>>>>>>> e1b36fb5042d02f0cc9e229bf7701165b440b4be
public class Platform {
 
	public static void main(String[] args) {
        String fileName= "adosAleatoires.csv";
        File file= new File(fileName);
 
        // this gives you a 2-dimensional array of strings
        List<List<String>> lines = new ArrayList<>();
        Scanner inputStream;
 
        try{
            inputStream = new Scanner(file);
 
            while(inputStream.hasNext()){
                String line= inputStream.next();
                String[] values = line.split(";");
                // this adds the currently parsed line to the 2-dimensional string array
                lines.add(Arrays.asList(values));
            }
 
            inputStream.close();
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }
 
        // the following code lets you iterate through the 2-dimensional array
        int lineNo = 1;
        for(List<String> line: lines) {
            int columnNo = 1;
            for (String value: line) {
                System.out.println("Line " + lineNo + " Column " + columnNo + ": " + value);
                columnNo++;
            }
            lineNo++;
        }
        String fileName1= "frequent-seq.csv";
        File file1= new File(fileName1);
 
        // this gives you a 2-dimensional array of strings
        List<List<String>> lines1 = new ArrayList<>();
        Scanner inputStream1;
 
        try{
            inputStream1 = new Scanner(file1);
 
            while(inputStream1.hasNext()){
                String line1= inputStream1.next();
                String[] values = line1.split(";");
                // this adds the currently parsed line to the 2-dimensional string array
                lines1.add(Arrays.asList(values));
            }
 
            inputStream1.close();
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }
 
        // the following code lets you iterate through the 2-dimensional array
        int lineNo1 = 1;
        for(List<String> line1: lines1) {
            int columnNo1 = 1;
            for (String value: line1) {
                System.out.println("Line " + lineNo1 + " Column " + columnNo1 + ": " + value);
                columnNo1++;
            }
            lineNo1++;
        }
        String fileName2= "lignes.csv";
        File file2= new File(fileName2);
 
        // this gives you a 2-dimensional array of strings
        List<List<String>> lines2 = new ArrayList<>();
        Scanner inputStream2;
 
        try{
            inputStream2 = new Scanner(file2);
 
            while(inputStream2.hasNext()){
                String line2= inputStream2.next();
                String[] values = line2.split(";");
                // this adds the currently parsed line to the 2-dimensional string array
                lines.add(Arrays.asList(values));
            }
 
            inputStream2.close();
        }catch (FileNotFoundException e) {
            e.printStackTrace();
        }
 
        // the following code lets you iterate through the 2-dimensional array
        int lineNo2 = 1;
        for(List<String> line2: lines2) {
            int columnNo2 = 1;
            for (String value: line2) {
                System.out.println("Line " + lineNo2 + " Column " + columnNo2 + ": " + value);
                columnNo2++;
            }
            lineNo1++;
        }
    }
 
}