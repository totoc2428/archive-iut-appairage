package poo.exception.search;

import ihm.ErrorPopUpWindow;

public class TeenNotFound extends Exception {
    public TeenNotFound() {
        super("Cet élève est inconnu dans la liste fournie.");
        new ErrorPopUpWindow("w", super.getMessage());

    }
}
