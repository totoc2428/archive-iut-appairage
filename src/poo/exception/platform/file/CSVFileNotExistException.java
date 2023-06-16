package poo.exception.platform.file;

public class CSVFileNotExistException extends Exception {
    public CSVFileNotExistException() {
        super("Le fichier donner en paramètre n'existe pas");
    }
}
