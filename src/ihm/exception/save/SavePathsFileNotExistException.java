package ihm.exception.save;

import ihm.PopUpWindow;

public class SavePathsFileNotExistException extends Exception {
    public SavePathsFileNotExistException() {
        super("Le fichier spécifier n'existe pas !");
        new PopUpWindow("ERROR", getMessage());
    }
}
