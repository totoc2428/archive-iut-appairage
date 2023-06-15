package poo.exception.data;

public class DataNotFoundException extends Exception {
    public DataNotFoundException() {
        super("Error in Data reading");
    }
}
