package poo.exception.view;

import ihm.PopUpWindow;

public class CountrySelectionIsSameException extends Exception {
    public CountrySelectionIsSameException() {
        super("Les pays d'affectation ne peuvent pas être les mêmes !");
        new PopUpWindow("ERROR", getMessage());
    }
}
