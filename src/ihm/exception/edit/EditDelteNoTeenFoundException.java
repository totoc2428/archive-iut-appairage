package ihm.exception.edit;

import ihm.PopUpWindow;

public class EditDelteNoTeenFoundException extends Exception {
    public EditDelteNoTeenFoundException() {
        super("Les paramètres spécifier ne corresponde avec auccun élève dans la liste fournit : Impossible de suprimer un élément inexistant !");
        new PopUpWindow("ERROR", super.getMessage());
    }
}
