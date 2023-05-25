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
    private final String[] ORDERLIST = new String[]{"HOBBIES","GUEST_ANIMAL_ALLERGY","HOST_HAS_ANIMAL","GUEST_FOOD","HOST_FOOD","GENDER","PAIR_GENDER","HISTORY"};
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
                        if(tabline[i].equals("")){
                            arrayLigne.add("");
                        }else{
                            arrayLigne.add(i, tabline[i]);
                        }
                    }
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
    public ArrayList<Teenager> toTeenagers(){
        ArrayList<Teenager> teenagerslList = new ArrayList<Teenager>();
        for (int i = 0; i < tab.size(); i++) {
            Teenager teen = new Teenager(i, tab.get(i).get(1),tab.get(i).get(0),LocalDate.parse(tab.get(i).get(3)),Country.valueOf(tab.get(i).get(2)));
            HashMap<CriterionName, Criterion> requirements = new HashMap<CriterionName, Criterion>();

            for(int j = 0 ; j < tab.get(i).size()-4; j++){          
                Criterion c = new Criterion(tab.get(i).get(j+4),ORDERLIST[j] );
                requirements.put(CriterionName.valueOf(ORDERLIST[j]),c);
            }
            teen.setRequirements(requirements);
            teenagerslList.add(teen);
        }
        
        return teenagerslList;
    }

}
