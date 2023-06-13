package poo;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import javax.swing.text.View;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import poo.data.DataCSV;

public class Platform extends Application {
    private ArrayList<Teenager> teenagers;
    private HashMap<Teenager, Teenager> affectation = new HashMap<Teenager, Teenager>();
    private HashMap<Teenager, Teenager> history;
    private FXMLLoader loader = new FXMLLoader();
    private java.net.URL fxmlFileUrl = getClass().getResource("main.fxml");

    public void init() {

    }

    @Override
    public void start(Stage stage) throws Exception {
        if (fxmlFileUrl == null) {
            System.out.println("Impossible de charger le fichier fxml");
            System.exit(-1);
        }
        loader.setLocation(fxmlFileUrl);
        Parent root = loader.load();

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("SAÉ2.01|2.02|Logiciel d'attribution de pairs");
        stage.show();
        select();

    }

    public void select() {
        Button importationOpenFolderButton = ((Button) loader.getNamespace().get("importationOpenFolderButton"));
        TextField selectionAdressBarInput = ((TextField) loader.getNamespace().get("selectionAdressBarInput"));
        ProgressBar importationProgressBar = ((ProgressBar) loader.getNamespace().get("importationProgressBar"));
        Button importationMainButton = ((Button) loader.getNamespace().get("importationMainButton"));
        Label importationProgressBarValue = ((Label) loader.getNamespace().get("importationProgressBarValue"));
        Label importationTextValue = ((Label) loader.getNamespace().get("importationTextValue"));
        importationOpenFolderButton.setOnAction(event -> {
            final FileChooser dialog = new FileChooser();
            dialog.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Fichier csv", "*.csv"));
            dialog.setTitle("Choississez un fichier");
            final File directory = dialog.showOpenDialog(importationOpenFolderButton.getScene().getWindow());
            if (directory != null) {
                selectionAdressBarInput.setText(directory.getAbsolutePath());
            }
        });
        importationMainButton.setOnAction(event -> {
            importationProgressBar.setStyle("-fx-accent: #00CED1;");
            importationProgressBar.setProgress(0.25);
            importationProgressBarValue.setText(importationProgressBar.getProgress() * 100 + "%");
            importationTextValue.setText("Vérification des sources...");
            if (!selectionAdressBarInput.getText().isEmpty()) {
                teenagers = new DataCSV(selectionAdressBarInput.getText()).toTeenagers();
                importationProgressBar.setProgress(0.40);
                importationProgressBarValue.setText(importationProgressBar.getProgress() * 100 + "%");
                importationTextValue.setText("Lecture du fichier ...");
                if (teenagers != null) {
                    teenagers = new DataCSV(selectionAdressBarInput.getText()).toTeenagers();
                    for (Teenager t : teenagers) {/// A changer avec le graphe @Pierre
                        affectation.put(t, t);
                    }
                    importationProgressBar.setProgress(1);
                    importationProgressBarValue.setText(importationProgressBar.getProgress() * 100 + "%");
                    importationTextValue.setText("Fichier charger.");
                    importationProgressBar.setStyle("-fx-accent: #32CD32;");
                    view();
                } else {
                    importationProgressBar.setStyle("-fx-accent: red;");
                    importationTextValue.setText("Erreur : Une érreur est survenue lors de lecture des données.");
                }
            } else {
                importationProgressBar.setStyle("-fx-accent: red;");
                importationTextValue.setText("Erreur : le répertoire spécifier est vide.");
            }
        });

    }

    public void view() {
        System.out.println("début de view");
        TableView viewTab = ((TableView) loader.getNamespace().get("viewTab"));

        TableColumn viewTabNationality = (TableColumn) loader.getNamespace()
                .get("viewTabNationality");
        TableColumn viewTabName = (TableColumn) loader.getNamespace()
                .get("viewTabName");
        TableColumn viewTabForeName = (TableColumn) loader.getNamespace()
                .get("viewTabForeName");
        TableColumn viewTabNationality_A = (TableColumn) loader.getNamespace()
                .get("viewTabNationality_A");
        TableColumn viewTabName_A = (TableColumn) loader.getNamespace()
                .get("viewTabName_A");
        TableColumn viewTabForeName_A = (TableColumn) loader.getNamespace()
                .get("viewTabForeName_A");
        viewTab.setEditable(true);

        viewTabNationality.setCellValueFactory(new PropertyValueFactory<TeenRow, String>("country"));
        viewTabName.setCellValueFactory(new PropertyValueFactory<TeenRow, String>("name"));
        viewTabForeName.setCellValueFactory(new PropertyValueFactory<TeenRow, String>("foreName"));
        viewTabNationality_A.setCellValueFactory(new PropertyValueFactory<TeenRow, String>("affectedCountry"));
        viewTabName_A.setCellValueFactory(new PropertyValueFactory<TeenRow, String>("affectedName"));
        viewTabForeName_A.setCellValueFactory(new PropertyValueFactory<TeenRow, String>("affectedForeName"));

        ObservableList<TeenRow> data = FXCollections.observableArrayList();
        HashMap<Country, String> emoji = new HashMap<Country, String>();
        emoji.put(Country.FRANCE, "\uD83C\uDDEB\uD83C\uDDF7");
        emoji.put(Country.GERMANY, "\uD83C\uDDE9\uD83C\uDDEA");
        emoji.put(Country.ITALY, "\uD83C\uDDEE\uD83C\uDDF9");
        emoji.put(Country.SPAIN, "\uD83C\uDDEA\uD83C\uDDF8");
        System.out.println("On a prit le tableau et tt ");
        for (Teenager t : teenagers) {
            Teenager a = affectation.get(t);
            System.out.println("On est dnas la boucle ");
            if (a != null) {
                data.add(new TeenRow(emoji.get(t.getCountry()), t.getName(), t.getForename(), emoji.get(a.getCountry()),
                        a.getName(), a.getForename()));
            } else {
                data.add(new TeenRow(emoji.get(t.getCountry()), t.getName(), t.getForename()));
            }
        }
        viewTab.setItems(data);
        viewTab.refresh();
        System.out.println("actualisé");
        System.out.println(affectation.toString());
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