package POO;
import java.util.ArrayList;

public class Platform {
	public static void main(String[] args) {
        DataCSV databrut = new DataCSV("C:/Users/Charles/Documents/IUT/SAE/SAE2.01_02/C2/ressources/adosAleatoires.csv");
        //System.out.println(databrut);
        ArrayList<Teenager> teenagers = databrut.toStudent();
        System.out.println(teenagers);
        System.out.println(databrut.getTab());
    }
    
 
}