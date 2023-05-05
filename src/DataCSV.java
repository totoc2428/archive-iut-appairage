import java.util.ArrayList;

import POO.Teenager;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

package POO;
//class de trie

public class DataCSV {
    private final String SEPARATEUR = ";";
    private ArrayList<ArrayList<String>> tab;
    private String fileName;
     
    public DataCSV(String fileName){
        this.fileName = fileName;
        this.tab = new ArrayList<ArrayList<String>>();
        this.load();
    }
    public void load(){
        String line = " ";
        try{
            try (BufferedReader br = new BufferedReader(new FileReader(this.fileName))) {
                while( ( line =br.readLine() ) !=null ){
                    ArrayList<String> arrayLigne = new ArrayList<String>();
                    String[] tabline = line.split(SEPARATEUR);
                    for(int i = 0; tabline.length > i; i++){
                        arrayLigne.add(i, tabline[i]);
                    }
                    this.tab.add(arrayLigne);
                                    
                }
            }
        }
        catch(FileNotFoundException e){
            e.printStackTrace();
            System.out.println("File not Found");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
    @Override
    public String toString() {
        return "DataCSV [SEPARATEUR=" + SEPARATEUR + ", fileName=" + fileName + ", =" +  tab.toString() + "]";
    }
    public ArrayList<ArrayList<String>> getTab() {
        return this.tab;
    }
    public ArrayList<Teenager> toStudent(){
        ArrayList<Teenager> teenlist = new ArrayList<Teenager>();
        for(int i = 0; i < this.tab.size(); i++){
            Teenager temp = new Teenager(i,this.tab.get(i).get(2));//Case du nom dans le fichier 
            teenlist.add(i,temp);
        }
    }

}
