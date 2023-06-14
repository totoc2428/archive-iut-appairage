package poo.exception.save;

import ihm.PopUpWindow;

public class SavePathsIsEmptyException extends Exception {
    public SavePathsIsEmptyException() {
        super("Chargez d'abord un fichier. Vous ne pouvez pas enrgestrer un fichier vide.");
        new PopUpWindow("ERROR", getMessage());
    }
}
