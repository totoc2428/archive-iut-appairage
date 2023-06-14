package poo.exception.search;

import ihm.PopUpWindow;

public class NotBreakableException extends Exception {
    public NotBreakableException() {
        super("Ce couple ne peut pas être cassé.");
        new PopUpWindow("ERROR", getMessage());
    }
}
