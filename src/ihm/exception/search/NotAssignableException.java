package ihm.exception.search;

import ihm.PopUpWindow;

public class NotAssignableException extends Exception {
    public NotAssignableException() {
        super("Ce couple ne peut pas être marquer comme non assignable.");
        new PopUpWindow("ERROR", getMessage());
    }
}
