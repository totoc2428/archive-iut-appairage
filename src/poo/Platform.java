package poo;

import poo.data.DataCSV;
import poo.exception.platform.choice.IncorrectChoiceException;
import poo.exception.platform.file.CSVNotFoundException;
import poo.exception.platform.file.NotFileException;

import java.io.File;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

import static graph.AffectationUtil.makeAffectation;

public class Platform {
    public static final String GREEN = "\033[0;32m";
    public static final String BLUE = "\033[0;34m";
    public static final String RED = "\033[0;31m";
    public static final String RESET = "\033[0m";
    private static final HashMap<Teenager, Teenager> affectation = new HashMap<>();
    public static Country country;
    public static Country affectedCountry;
    public static String fileNameSave;
    private static ArrayList<Teenager> teenagers = new ArrayList<>();

    public static void readCsv(File fileName) {
        System.out.println("\n\n\n\n" + BLUE + "[i] Lecture du fichier csv..." + RESET);
        teenagers = new DataCSV(fileName.getAbsolutePath()).toTeenagers();
        System.out.println(GREEN + "[*] Le fichier a bien ete lue." + RESET);
        System.out.println(BLUE + "[i] Lecture du fichier csv..." + RESET);
        makeAffectation(teenagers, country, affectedCountry);
        System.out.println(GREEN + "[*] Les affectation ont bien été réalisées." + RESET);
        fileNameSave = fileName.getAbsolutePath();

    }

    public static void makeCsv(File fileName) {
        System.out.println("\n\n\n\n" + BLUE + "[i] Creation du fichier csv..." + RESET);

        if (fileName.isFile()) {
            teenagers.clear();
            DataCSV d = new DataCSV(fileName.getAbsolutePath());
            System.out.println(BLUE + "[i] Écriture du fichier csv..." + RESET);
            d.Write(teenagers);
            teenagers = d.toTeenagers();
            System.out.println(GREEN + "[*] Le fichier a bien ete cree." + RESET);
            fileNameSave = fileName.getAbsolutePath();
        } else {
            new NotFileException();
        }
    }

    public static int makeChoice(ArrayList<String> choiceList) {
        System.out.println(BLUE + "[i] Veuillez choisir une option : ");
        int i = 1;
        for (String choice : choiceList) {
            System.out.println("[" + i + "]" + choice);
            i += 1;
        }
        String r = new Scanner(System.in).nextLine();
        try {
            int choice = Integer.parseInt(r);
            if (choice > choiceList.size() + 1) {
                new IncorrectChoiceException();
            } else {
                return choice;
            }
        } catch (NumberFormatException e) {
            new IncorrectChoiceException();
        }
        return -1;
    }

    public static void view() {
        System.out.println("_________________________________________________");
        if (teenagers.size() == 0) {
            System.out.println(RED + "[x] Aucune données à afficher." + RESET);
        } else {
            System.out.println("| Nationalité | Nom  | Prénom | Nationalité_A | Nom_A | Prénom_A |");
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
        System.out.println("\n\n\n\n" + BLUE + "[i] Recherche d'un élèves :");
        Teenager t = findTeenager(name, foreName);
        if (t != null) {
            Teenager a = findAffectedTeenager(name, foreName);
            if (a != null) {
                System.out.println("Nom : " + t.getName() + "           Nom : " + a.getName());
                System.out.println("Prénom : " + t.getName() + "        Prénom :" + a.getForename());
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
                System.out.println(RED + "[x] Pas d'appariements trouver !" + RESET);
            }
        } else {
            System.out.println(RED + "[x] Pas d'étudiants trouver dans la liste fournie !" + RESET);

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
        System.out.println(RESET + "IUT-A | Université de Lille");
        System.out.println("sae201-02 | Logiciel d'attribution des pairs :");
        if (args.length != 0) {
            if (args[0].contains("-") && !args[0].contains(".csv")) {
                if (args[0].contains("m") && args.length == 1) {
                    if (args[1].contains(".csv")) {
                        makeCsv(Paths.get(args[1]).toFile());
                    } else {
                        new CSVNotFoundException();
                    }
                }
            } else if (args[0].contains(".csv")) {
                if (Paths.get(args[0]).toFile().exists()) {
                    readCsv(Paths.get(args[0]).toFile());
                } else {
                    new CSVNotFoundException();
                }
            } else {
                System.out.println(RED + "[x] Les options spécifier sont invalides.");
                init(null);
            }
        } else {
            System.out.println(BLUE + "[i] Aucun Chemin n'a été specifier : " + RESET);
            System.out.println(BLUE + "[i] Aucune option n'a été specifier : " +
                    RESET);
            int choice = makeChoice(
                    new ArrayList<>(Arrays.asList("1. Importer un fichier", "2. Créer un nouveau fichier")));
            if (choice == 1) {
                String r = new Scanner(System.in).nextLine();
                readCsv(Paths.get(r).toFile());
            } else if (choice == 2) {
                String r = new Scanner(System.in).nextLine();
                makeCsv(Paths.get(r).toFile());
            } else {
                new IncorrectChoiceException();
            }

        }
    }

    public static void save() {
        int savechoice = makeChoice(new ArrayList<String>(Arrays.asList("1. enregistrer", "2. enregistrer sous")));
        if (savechoice == 2) {
            String file = new Scanner(System.in).nextLine();
            if (Paths.get(file).toFile().isFile()) {
                new DataCSV(file).Write(teenagers);
                System.out.println(GREEN + "[*] Modifications sauvegarder.");
            } else {
                new CSVNotFoundException();
            }
        } else {
            new DataCSV(fileNameSave).Write(teenagers);
            System.out.println(GREEN + "[*] Modifications sauvegarder.");
        }
    }

    public static void editCountry() {
        System.out.print("Selectionez le pays d'acceuil :  ");
        String c1 = new Scanner(System.in).nextLine();
        System.out.print("Selectionez le hote :  ");
        String c2 = new Scanner(System.in).nextLine();
        country = Country.valueOf(c1);
        affectedCountry = country.valueOf(c2);
    }

    public static void programloop() {
        ArrayList<String> ChoiceList = new ArrayList<String>(
                Arrays.asList("1. Importer un fichier", "2. Créer un fichier", "3. Visualiser les donnèes",
                        "4. Editer les apairements ", "5 voirs les information spécifique", "6. sauvegarder",
                        "7. quitter le programe"));
        int choice = makeChoice(ChoiceList);
        while (choice != 6) {
            if (choice == 1) {
                String r = new Scanner(System.in).nextLine();
                readCsv(Paths.get(r).toFile());

            } else if (choice == 2) {
                String r = new Scanner(System.in).nextLine();
                makeCsv(Paths.get(r).toFile());

            } else if (choice == 3) {
                view();

            } else if (choice == 4) {
                editCountry();
            } else if (choice == 5) {
                System.out.println("\n \n \n \n " + BLUE + "[i] Affichage des donnees" + RESET);
                int choice5 = makeChoice(
                        new ArrayList<String>(Arrays.asList("1. Afficher tous", "2. Selectioner un nom spécifique")));
                if (choice5 == 1) {
                    for (Teenager t : teenagers) {
                        search(t.getName(), t.getForename());
                    }
                } else {
                    System.out.print("Selectionez le nom :  ");
                    String name = new Scanner(System.in).nextLine();
                    System.out.print("Selectionez le prenom :  ");
                    String foreName = new Scanner(System.in).nextLine();
                    search(name, foreName);
                }

            } else if (choice == 6) {
                save();
            }
            makeChoice(ChoiceList);

        }
        if (choice == 7) {
            System.out.println(BLUE + "[i] Votre travail n'est pas enregistrer voulez vous sauvgarder ?" + RESET);
            int savechoice = makeChoice(new ArrayList<String>(Arrays.asList("1. oui", "2. non")));
            if (savechoice == 1) {
                save();
            }

        }

    }

    public static void main(String[] args) {
        System.out.println(RESET + "IUT-A | Université de Lille");
        System.out.println("sae201-02 | Logiciel d'attribution des pairs :");
        init(args);
        programloop();

    }
}