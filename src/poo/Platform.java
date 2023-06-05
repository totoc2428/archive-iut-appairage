package poo;

import poo.data.DataCSV;

import java.util.ArrayList;

import poo.data.DataCSV;

public class Platform {
    public static void main(String[] args) {
        DataCSV databrut = new DataCSV(
                "C:/Users/Charles/Documents/IUT/SAE/SAE2.01_02/C2/ressources/adosAleatoiresTest.csv");
        // System.out.println(databrut);
        ArrayList<Teenager> teenagers = databrut.toTeenagers();
        System.out.println(teenagers);
        System.out.println("\n \n \n \n \n");
        System.out.println(teenagers.get(0));
        databrut.Write(teenagers);
    }

}