package poo.exception.platform.file;

public class NotFileException extends Exception {
    public NotFileException() {
        super("Le chemin n'est pas un fichier");
    }
}
