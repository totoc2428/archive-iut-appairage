package ihm.exception.file;

import ihm.PopUpWindow;

public class FileReadingException extends Exception {
    public FileReadingException() {
        super("Le fichier spécifier est introuvable.");
        new PopUpWindow("ERROR", super.getMessage());
    }
}
