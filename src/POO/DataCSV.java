package POO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;


public class DataCSV {
    private final String SEPARATEUR = ";";
    private final String[] ORDERLIST = new String[]{"GUEST_ANIMAL_ALLERGY","HOST_HAS_ANIMAL","GUEST_FOOD","HOST_FOOD","GENDER","PAIR_GENDER","HISTORY"};
    private String fileName;
    private ArrayList<ArrayList<String>> tab;
     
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
                        System.out.print(tabline[i] + " | ");
                        arrayLigne.add(i, tabline[i]);
                    }
                    System.out.print("\n");
                    System.out.println("_____");
                    this.tab.add(arrayLigne);
                                    
                }
                this.tab.remove(0);
                br.close();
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
        ArrayList<Teenager> teenagerslList = new ArrayList<Teenager>();
        for (int i = 0; i < tab.size(); i++) {
            Teenager teen = new Teenager(i, tab.get(i).get(1),tab.get(i).get(0),LocalDate.parse(tab.get(i).get(3)),Country.valueOf(tab.get(i).get(2)));
            HashMap<Criterion, String> requirements = new HashMap<Criterion, String>();
            for(int j = 4 ; j < ORDERLIST.length; j++){            
                if(tab.get(i).get(j).equals("")){
                    requirements.put(new Criterion(tab.get(i).get(j), ORDERLIST[j] ),tab.get(i).get(j));
                }else{
                    requirements.put(new Criterion("", ORDERLIST[j]),tab.get(i).get(j));
                }
            }
            teen.setRequirements(requirements);
            teenagerslList.add(teen);
        }
        
        return teenagerslList;
    }

}
