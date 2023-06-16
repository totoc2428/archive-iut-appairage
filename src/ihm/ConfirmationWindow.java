package ihm;

import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

public class ConfirmationWindow {
    private final boolean isConfirmed;

    public ConfirmationWindow(String message) {
        Alert alert = new Alert(AlertType.CONFIRMATION);
        alert.setTitle(" [?] Demande de Confirmation : ");
        alert.setHeaderText("Êtes vous sur de vouloir continuer ?");
        alert.setContentText(message);

        Stage stage = (Stage) alert.getDialogPane().getScene().getWindow();
        stage.setAlwaysOnTop(true);
        alert.getButtonTypes().setAll(ButtonType.YES, ButtonType.NO);

        ButtonType userChoice = alert.showAndWait().orElse(ButtonType.NO);
        isConfirmed = (userChoice == ButtonType.YES);

    }

    public boolean getIsConfirmed() {
        return isConfirmed;
    }
}
