package poo;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

import fr.ulille.but.sae2_02.graphes.Arete;
import fr.ulille.but.sae2_02.graphes.CalculAffectation;
import fr.ulille.but.sae2_02.graphes.GrapheNonOrienteValue;
import graph.AffectationUtil;
import poo.data.DataCSV;
import poo.exception.platform.choice.IncorectChoiceException;
import poo.exception.platform.file.CSVNotFoundException;
import poo.exception.platform.file.NotFileException;

public class Platform {
    public static final String GREEN = "\033[0;32m";
    public static final String BLUE = "\033[0;34m";
    public static final String RED = "\033[0;31m";
    public static final String RESET = "\033[0m";
    private static Country country = Country.FRANCE;
    private static Country affectedCountry = Country.GERMANY;
    private static ArrayList<Teenager> teenagers = new ArrayList<Teenager>();
    private static HashMap<Teenager, Teenager> affectation = new HashMap<Teenager, Teenager>();

    public static void makeAffectation(Country guestCountry, Country hostCountry) {
        GrapheNonOrienteValue<Teenager> graph = new GrapheNonOrienteValue<>();
        ArrayList<Teenager> guestCountryTeens = new ArrayList<>(), tmpGuest = new ArrayList<>();
        ArrayList<Teenager> hostCountryTeens = new ArrayList<>(), tmpHost = new ArrayList<>();
        System.out.println(BLUE + "[i] Creation des appairements " + RESET);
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
        System.out.println(GREEN + "[*] Couple Appairees. " + RESET);

    }

    public void viewAffectation() {

    }

    public static void readCsv(File fileName) {
        System.out.println("\n \n \n \n " + BLUE + "[i] Lecture du fichier csv..." + RESET);
        teenagers = new DataCSV(fileName.getAbsolutePath().toString()).toTeenagers();
        System.out.println(GREEN + "[*] Le fichier a bien ete lue." + RESET);
        System.out.println(BLUE + "[i] Lecture du fichier csv..." + RESET);
        makeAffectation(country, affectedCountry);
        System.out.println(GREEN + "[*] Les affectation ont bien ete realisees." + RESET);
    }

    public static void makeCsv(File fileName) {
        System.out.println("\n \n \n \n " + BLUE + "[i] Creation du fichier csv..." + RESET);

        if (fileName.isFile()) {
            teenagers.clear();
            DataCSV d = new DataCSV(fileName.getAbsolutePath().toString());
            System.out.println(BLUE + "[i] Ecriture du fichier csv..." + RESET);
            d.Write(teenagers);
            teenagers = d.toTeenagers();
            System.out.println(GREEN + "[*] Le fichier a bien ete cree." + RESET);
        } else {
            new NotFileException();
        }
    }

    public static int makeChoice(ArrayList<String> choiceList) {
        System.out.println(BLUE + "[i] Veuillez choisier une option : ");
        int i = 1;
        for (String choice : choiceList) {
            System.out.println("[" + i + "]" + choice);
            i += 1;
        }
        String r = new Scanner(System.in).nextLine();
        try {
            int choice = Integer.parseInt(r);
            if (choice > choiceList.size() + 1) {
                new IncorectChoiceException();
            } else {
                return choice;
            }
        } catch (NumberFormatException e) {
            new IncorectChoiceException();
        }
        return -1;
    }

    public static void view() {
        System.out.println("\n \n \n \n " + BLUE + "[i] Affichage des donnees");
        if (teenagers.size() == 0) {
            System.out.println(RED + "[x] Auccune donnèes à afficher." + RESET);
        } else {
            System.out.println("| Nationalite | Nom  | Prenom | Nationalite_A | Nom_A | Prenom_A |");
            for (Teenager t : teenagers) {
                Teenager a = findAffectedTeenager(t.getName(), t.getForename());
                if (t.getCountry() == country || t.getCountry() == affectedCountry) {
                    if (a != null) {
                        System.out.println("| " + t.getCountry().getFrenchValue() + " | " + t.getName() + " | "
                                + t.getForename() + " | " + a.getCountry().getFrenchValue() + " | " + a.getName()
                                + " | " + a.getForename() + " |");
                    } else {
                        System.out.println("| " + t.getCountry().getFrenchValue() + " | " + t.getName() + " | "
                                + t.getForename() + " |   N/A    |    N/A   |   N/A  |");
                    }
                }
            }
        }
    }

    public static void search(String name, String foreName) {
        System.out.println("\n \n \n \n " + BLUE + "[i] Recherche d'un eleves :");
        Teenager t = findTeenager(name, foreName);
        if (t != null) {
            Teenager a = findAffectedTeenager(name, foreName);
            if (a != null) {
                System.out.println("Nom : " + t.getName() + "           Nom : " + a.getName());
                System.out.println("Prenom : " + t.getName() + "        Prenom :" + a.getForename());
                System.out.println("Ne le : " + t.getBirthDate() + "     Ne le : " + a.getBirthDate());
                System.out.println(t.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue()
                        .equals(a.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue())
                        && t.getRequirements().get(CriterionName.HOST_HAS_ANIMAL).getValue()
                                .equals(a.getRequirements()
                                        .get(CriterionName.HOST_HAS_ANIMAL).getValue())
                                                ? "Allergie aux animaux : " + GREEN + " [*]" + RESET
                                                : " Allergie aux animaux :" + RED + " [x] " + RESET);
                System.out.println(t.getRequirements().get(CriterionName.HOBBIES)
                        .getValue().equals(a.getRequirements().get(CriterionName.HOBBIES).getValue())
                                ? "Loisir :  " + GREEN + " [*]" + RESET
                                : " Loisir : " + RED + " [x] " + RESET);
                System.out.println(t.getRequirements().get(CriterionName.GUEST_FOOD)
                        .getValue().equals(a.getRequirements().get(CriterionName.GUEST_FOOD).getValue())
                        && t.getRequirements().get(CriterionName.HOST_FOOD).getValue()
                                .equals(a.getRequirements()
                                        .get(CriterionName.HOST_FOOD).getValue())
                                                ? "Nourriture : " + GREEN + " [*]" + RESET
                                                : " Nourriture : " + RED + " [x] " + RESET);
                if (t.getRequirements().get(CriterionName.PAIR_GENDER) != null) {
                    System.out.println(t.getRequirements().get(CriterionName.PAIR_GENDER).getValue()
                            .equals(a.getRequirements().get(CriterionName.GENDER).getValue())
                                    ? " Genre : " + GREEN + " [*]" + RESET
                                    : "Genre : " + RED + " [x] " + RESET);
                } else {
                    System.out.println("Genre : " + GREEN + " [*]" + RESET);

                }
            } else {
                System.out.println(RED + "[x] Pas d'aipairements trouver !" + RESET);
            }
        } else {
            System.out.println(RED + "[x] Pas d'etutiands trouver dans la liste fournie !" + RESET);

        }
    }

    public static Teenager findTeenager(String name, String foreName) {
        for (Teenager t : teenagers) {
            if (t.getName().equals(name) && t.getForename().equals(foreName)) {
                return t;
            }
        }
        return null;
    }

    public static Teenager findAffectedTeenager(String name, String foreName) {
        return affectation.get(findTeenager(name, foreName));
    }

    public static void main(String[] args) {
        System.out.println(RESET + "IUT-A | Universite de Lille");
        System.out.println("sae201-02 | Logiciel d'atribution des pairs :");
        // if (args.length != 0) {
        // if (args.length > 0) {
        // if (args[0].contains("-") && !args[0].contains(".csv")) {
        // if (args[0].contains("m") && args.length == 1) {
        // if (args[1].contains(".csv")) {
        // makeCsv(Paths.get(args[1]).toFile());
        // }
        // }
        // } else if (args[0].contains(".csv")) {
        // if (Paths.get(args[0]).toFile().exists()) {
        // readCsv(Paths.get(args[0]).toFile());
        // } else {
        // new CSVNotFoundException();
        // }
        // } else {
        // System.out.println(RED + "[x] Les options spécifier sont invalides.");
        // main(null);
        // }
        // }
        // } else {
        // System.out.println(BLUE + "[i] Auccun Chemin n'a eter specifier : " + RESET);
        // System.out.println(BLUE + "[i] Auccune option n'a eter specifier : " +
        // RESET);
        // int choice = makeChoice(
        // new ArrayList<String>(Arrays.asList("1. Importer un fichier", "2. Creer un
        // nouveau fichier")));
        // if (choice == 1) {
        // String r = new Scanner(System.in).nextLine();
        // readCsv(Paths.get(r).toFile());
        // } else if (choice == 2) {
        // String r = new Scanner(System.in).nextLine();
        // } else {
        // new IncorectChoiceException();
        // }
        //
        // // demander un chemin
        // }
        readCsv(Paths.get("C:/Users/Charles/Documents/IUT/SAE/SAE2.01_02/C2/ressources/data/adosAleatoires.csv")
                .toFile());
        view();
        search("Talbot", "Leander");
    }
}