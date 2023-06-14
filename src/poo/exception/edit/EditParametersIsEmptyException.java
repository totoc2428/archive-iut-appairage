package poo.exception.edit;

import ihm.PopUpWindow;

public class EditParametersIsEmptyException extends Exception {
    public EditParametersIsEmptyException() {
        super("La sélection ne correspond à aucune donnée dans la liste fournie");
        new PopUpWindow("WARNING", super.getMessage());
    }
}