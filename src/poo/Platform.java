package poo;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.DirectoryChooser;
import javafx.stage.Stage;
import poo.data.DataCSV;

public class Platform extends Application {
    ArrayList<Teenager> teenagers;
    HashMap<Teenager, Teenager> affectation;
    HashMap<Teenager, Teenager> history;
    FXMLLoader loader = new FXMLLoader();
    java.net.URL fxmlFileUrl = getClass().getResource("main.fxml");
    @FXML
    Button importationOpenFolderButton;
    TextField selectionAdressBarInput;
    Button importationMainButton;

    public void init() {

    }

    @Override
    public void start(Stage stage) throws Exception {
        loader.setLocation(fxmlFileUrl);
        Parent root = loader.load();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("SAÉ2.01|2.02|Logiciel d'attribution de pairs");
        stage.show();
        select();

    }

    public void select() {

        importationOpenFolderButton.setOnAction(actionEvent -> {
            final DirectoryChooser dialog = new DirectoryChooser();
            final File directory = dialog.showDialog(importationOpenFolderButton.getScene().getWindow());
            if (directory != null) {
                selectionAdressBarInput.appendText(directory.getAbsolutePath());
            }
        });
        importationMainButton.setOnAction(actionEvent -> {
            teenagers = new DataCSV(selectionAdressBarInput.getText()).toTeenagers();
        });
    }

    public void view() {

    }

    public void search(String name, String forename, Country country) {
        if (name == null && forename == null && country == null) {

        } else {

        }

    }

    public void edit(String name, String forename, Country country) {
        if (name == null && forename == null && country == null) {

        } else {

        }

    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}