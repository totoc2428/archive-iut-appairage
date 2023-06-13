package poo.exception.edit;

import ihm.PopUpWindow;

public class EditParametersIsEmptyException extends Exception {
    public EditParametersIsEmptyException() {
        super("La sélection est vide ");
        new PopUpWindow("WARNING", getMessage());
    }
}