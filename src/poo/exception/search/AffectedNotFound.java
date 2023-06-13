package poo.exception.search;

import ihm.ErrorPopUpWindow;

public class AffectedNotFound extends Exception {
    public AffectedNotFound() {
        super("Pas d'apairements trouvée. Vérifier vos critères de selections.");
        new ErrorPopUpWindow("w", super.getMessage());

    }

}
