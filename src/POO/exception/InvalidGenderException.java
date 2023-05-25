package POO.exception;

public class InvalidGenderException extends Exception {
    public InvalidGenderException(){
        super("Gender is incompatible with criterion.");
    }
}
