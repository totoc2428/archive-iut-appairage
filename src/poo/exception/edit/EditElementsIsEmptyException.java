package poo.exception.edit;

import ihm.PopUpWindow;

public class EditElementsIsEmptyException extends Exception {
    public EditElementsIsEmptyException() {
        super("Le nom ou le prénom sont vide. Ces valeurs sont des identifiants unique elle ne peuvent pas être nulle.");
        new PopUpWindow("ERROR", getMessage());
    }
}
