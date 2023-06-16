package poo;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import fr.ulille.but.sae2_02.graphes.Arete;
import fr.ulille.but.sae2_02.graphes.CalculAffectation;
import fr.ulille.but.sae2_02.graphes.GrapheNonOrienteValue;
import graph.AffectationUtil;

public class Platform {
    public static final String GREEN = "\033[0;32m";
    public static final String BLUE = "\033[0;34m";
    public static final String RED = "\033[0;31mCe";
    public static final String RESET = "\033[0m";
    private ArrayList<Teenager> teenagers = new ArrayList<Teenager>();
    private HashMap<Teenager, Teenager> affectation = new HashMap<Teenager, Teenager>();

    public void makeAffectation(Country guestCountry, Country hostCountry) {
        GrapheNonOrienteValue<Teenager> graph = new GrapheNonOrienteValue<>();
        ArrayList<Teenager> guestCountryTeens = new ArrayList<>(), tmpGuest = new ArrayList<>();
        ArrayList<Teenager> hostCountryTeens = new ArrayList<>(), tmpHost = new ArrayList<>();
        for (Teenager teenager : teenagers) {
            if (teenager.getCountry() == guestCountry)
                tmpGuest.add(teenager);
            else if (teenager.getCountry() == hostCountry)
                tmpHost.add(teenager);
        }
        if (tmpHost.size() != tmpGuest.size()) {
            int i = 0;
            while (i < tmpGuest.size() && i < tmpHost.size()) {
                guestCountryTeens.add(tmpGuest.get(i));
                hostCountryTeens.add(tmpHost.get(i));
                i++;
            }
        }
        for (Teenager teenager : guestCountryTeens) {
            graph.ajouterSommet(teenager);
        }
        for (Teenager teenager : hostCountryTeens) {
            graph.ajouterSommet(teenager);
        }
        for (Teenager guest : guestCountryTeens) {
            for (Teenager host : hostCountryTeens) {
                graph.ajouterArete(host, guest, AffectationUtil.advancedWeight(host, guest));
            }
        }
        CalculAffectation<Teenager> calculAffectationTeens = new CalculAffectation<>(graph, guestCountryTeens,
                hostCountryTeens);
        List<Arete<Teenager>> aretes = calculAffectationTeens.calculerAffectation();
        for (Arete<Teenager> arete : aretes) {
            affectation.put(arete.getExtremite1(), arete.getExtremite2());
        }
    }

    public static void readCsv(File fileName) {

    }

    public static void makeCsv(File fileName) {

    }

    public static int makeChoice(ArrayList<String> choiceList) {
        System.out.println(BLUE + "[i] Veuillez choisier une option : ");
        int i = 1;
        for (String choice : choiceList) {
            System.out.println("[" + i + "]" + choice);
            i += 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        System.out.println(RESET + "IUT-A | Universite de Lille");
        System.out.println("sae201-02 | Logiciel d'atribution des pairs :");
        if (args.length != 0) {
            if (args.length > 0) {
                if (args[0].contains("-") && !args[0].contains(".csv")) {
                    if (args[0].contains("m") && args.length == 1) {
                        if (args[1].contains(".csv") && Paths.get(args[1]).toFile().isFile()) {

                        }
                    }
                } else if (args[0].contains(".csv")) {
                    if (Paths.get(args[0]).toFile().exists()) {
                        readCsv(Paths.get(args[0]).toFile());
                    }
                } else {

                }
            }
        } else {
            System.out.println(BLUE + "[i] Auccun Chemin n'a eter specifier : " + RESET);
            System.out.println(BLUE + "[i] Auccune option n'a eter specifier : " + RESET);

            // demander un chemin
        }
    }
}