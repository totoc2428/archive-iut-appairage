package ihm.exception.edit;

import ihm.PopUpWindow;

public class EditAddTeenAlreadyExistException extends Exception {
    public EditAddTeenAlreadyExistException() {
        super("Les paramètres spécifier font conflit avec un élève dans la liste fournit : Le couple nom-prénom doit être unique !");
        new PopUpWindow("ERROR", super.getMessage());

    }
}
