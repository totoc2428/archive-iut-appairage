package poo.exception.platform.file;

public class CSVNotFoundException extends Exception {
    public CSVNotFoundException() {
        super("Le chemins specifier n'existe pas.");
    }
}
