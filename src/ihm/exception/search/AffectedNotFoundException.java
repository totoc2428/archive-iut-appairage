package ihm.exception.search;

import ihm.PopUpWindow;

public class AffectedNotFoundException extends Exception {
    public AffectedNotFoundException() {
        super("Pas d'apairements trouvée. Vérifier vos critères de selections.");
        new PopUpWindow("ERROR", super.getMessage());

    }

}
