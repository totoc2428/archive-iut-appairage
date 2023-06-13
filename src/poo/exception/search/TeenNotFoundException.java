package poo.exception.search;

import ihm.PopUpWindow;

public class TeenNotFoundException extends Exception {
    public TeenNotFoundException() {
        super("Cet élève est inconnu dans la liste fournie.");
        new PopUpWindow("ERROR", super.getMessage());

    }
}
