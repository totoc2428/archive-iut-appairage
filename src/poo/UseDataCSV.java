package poo;

import poo.data.DataCSV;

public class UseDataCSV {
    public static void main(String[] args) {
        DataCSV data = new DataCSV("/home/infoetu/anthony.wittouck.etu/SAé/dev-oo_qu/C2/ressources/adosAleatoires.csv");
        System.out.println(data);
    }
}
