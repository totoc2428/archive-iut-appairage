package poo.data;

import java.time.LocalDate;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;

import poo.Country;
import poo.Criterion;
import poo.CriterionName;
import poo.Teenager;
import poo.exception.data.DataNotFoundException;

public class DataCSV {
    private final String SEPARATEUR = ";";
    private final String[] ORDERLIST = new String[] { "HOBBIES", "GUEST_ANIMAL_ALLERGY", "HOST_HAS_ANIMAL",
            "GUEST_FOOD", "HOST_FOOD", "GENDER", "PAIR_GENDER", "HISTORY" };
    private String fileName;
    private ArrayList<ArrayList<String>> tab;

    /**
     * the methods of constructor data CSV
     * 
     * @param fileName
     */
    public DataCSV(String fileName) {
        this.fileName = fileName;
        this.tab = new ArrayList<ArrayList<String>>();
        this.load();
    }

    /**
     * the method to load a csv file and update the tab atribut with the data save
     * in the csv file.
     */
    public void load() {
        String line = " ";
        try {
            try (BufferedReader br = new BufferedReader(new FileReader(this.fileName))) {
                while ((line = br.readLine()) != null) {
                    ArrayList<String> arrayLigne = new ArrayList<String>();
                    String[] tabline = line.split(SEPARATEUR);
                    for (int i = 0; tabline.length > i; i++) {
                        arrayLigne.add(i, tabline[i]);
                    }
                    this.tab.add(arrayLigne);

                }
                this.tab.remove(0);
                br.close();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            new DataNotFoundException();
        } catch (IOException e) {
            e.printStackTrace();
            new DataNotFoundException();
        }

    }

    @Override
    public String toString() {
        return "DataCSV [SEPARATEUR=" + SEPARATEUR + ", fileName=" + fileName + ", =" + tab.toString() + "]";
    }

    public ArrayList<ArrayList<String>> getTab() {
        return this.tab;
    }

    /**
     * Transform the string value on type teenager updated with all.
     * 
     * @return ArrayList<Teenager>
     */
    public ArrayList<Teenager> toTeenagers() {
        ArrayList<Teenager> teenagerslList = new ArrayList<Teenager>();
        for (int i = 0; i < tab.size(); i++) {
            Teenager teen = new Teenager(i, tab.get(i).get(1), tab.get(i).get(0), LocalDate.parse(tab.get(i).get(3)),
                    Country.valueOf(tab.get(i).get(2)));
            HashMap<CriterionName, Criterion> requirements = new HashMap<CriterionName, Criterion>();

            for (int j = 0; j < tab.get(i).size() - 4; j++) {
                Criterion c = new Criterion(tab.get(i).get(j + 4), ORDERLIST[j]);
                requirements.put(CriterionName.valueOf(ORDERLIST[j]), c);
            }
            teen.setRequirements(requirements);
            teenagerslList.add(teen);
        }

        return teenagerslList;
    }

    /**
     * Write in a file the ArrayList<Teenager> paramater in the specified file name.
     * This methods OVERWRITE the file.
     * 
     * @param teenagers
     */
    public void Write(ArrayList<Teenager> teenagers) {
        ArrayList<String> linetab = new ArrayList<String>();
        String firstline = "FORENAME;NAME;COUNTRY;BIRTH_DATE;";
        for (String str : this.ORDERLIST) {
            firstline += str + ";";
        }
        firstline = firstline.substring(0, firstline.length() - 1);
        linetab.add(firstline);
        for (Teenager teen : teenagers) {
            String hobbies = teen.getRequirements().get(CriterionName.HOBBIES) != null
                    ? teen.getRequirements().get(CriterionName.HOBBIES).getValue() + ";"
                    : ";";
            String gestAnimalAllergy = teen.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY) != null
                    ? teen.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue() + ";"
                    : ";";
            String hostHasAnimal = teen.getRequirements().get(CriterionName.HOST_HAS_ANIMAL) != null
                    ? teen.getRequirements().get(CriterionName.HOST_HAS_ANIMAL).getValue() + ";"
                    : ";";
            String guestFood = teen.getRequirements().get(CriterionName.GUEST_FOOD) != null
                    ? teen.getRequirements().get(CriterionName.GUEST_FOOD).getValue() + ";"
                    : ";";
            String hostFood = teen.getRequirements().get(CriterionName.HOST_FOOD) != null
                    ? teen.getRequirements().get(CriterionName.HOST_FOOD).getValue() + ";"
                    : ";";
            String gender = teen.getRequirements().get(CriterionName.GENDER) != null
                    ? teen.getRequirements().get(CriterionName.GENDER).getValue() + ";"
                    : ";";
            String pairGender = teen.getRequirements().get(CriterionName.PAIR_GENDER) != null
                    ? teen.getRequirements().get(CriterionName.PAIR_GENDER).getValue() + ";"
                    : ";";
            String history = teen.getRequirements().get(CriterionName.HISTORY) != null
                    ? teen.getRequirements().get(CriterionName.HISTORY).getValue()
                    : "";

            String data = teen.getForename() + ";" + teen.getName() + ";" + teen.getCountry() + ";"
                    + teen.getBirthDate() + ";" + hobbies + gestAnimalAllergy + hostHasAnimal + guestFood
                    + hostFood + gender + pairGender + history;
            linetab.add(data);
        }
        try (FileWriter fileWriter = new FileWriter(this.fileName)) {

            for (String line : linetab) {
                fileWriter.write(line);
                fileWriter.write("\n");
            }
            fileWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
            new DataNotFoundException();
        }
    }

}