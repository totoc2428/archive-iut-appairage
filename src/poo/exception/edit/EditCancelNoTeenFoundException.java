package poo.exception.edit;

import ihm.PopUpWindow;

public class EditCancelNoTeenFoundException extends Exception {
    public EditCancelNoTeenFoundException() {
        super("Les paramètres spécifier ne corresponde avec auccun élève dans la liste fournit : Impossible de reinitialiser sur un élément inexistant !");
        new PopUpWindow("ERROR", getMessage());
    }
}
