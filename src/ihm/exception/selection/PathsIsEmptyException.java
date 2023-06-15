package ihm.exception.selection;

import ihm.PopUpWindow;

public class PathsIsEmptyException extends Exception {
    public PathsIsEmptyException() {
        super("Spcécifier d'abors un chemin qui pointe vers un fichier");
        new PopUpWindow("ERREUR", super.getMessage());
    }
}
