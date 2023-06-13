package ihm;

import javafx.fxml.FXMLLoader;

public class ErrorPopUpWindow {
    FXMLLoader loader = new FXMLLoader();
    java.net.URL fxmlFileUrl = getClass().getResource("error.fxml");

    public ErrorPopUpWindow(String type, String message) {
        loader.setLocation(fxmlFileUrl);

    }
}
