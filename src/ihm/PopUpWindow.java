package ihm;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;

public class PopUpWindow {

    public PopUpWindow(String type, String message) {
        Alert alert = new Alert(AlertType.valueOf(type));
        alert.setTitle(alert.getAlertType() == AlertType.ERROR ? "/X\\ Erreur "
                : alert.getAlertType() == AlertType.WARNING ? "/§\\ Attention" : "[i] Information :");
        alert.setHeaderText(null);
        alert.setContentText(message);

        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.setAlwaysOnTop(true);

        alert.showAndWait();

    }
}
