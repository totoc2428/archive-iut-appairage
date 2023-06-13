package poo;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import ihm.TeenRow;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import poo.data.DataCSV;
import poo.exception.edit.EditParametersIsEmptyException;
import poo.exception.file.FileReadingException;
import poo.exception.search.AffectedNotFoundException;
import poo.exception.search.TeenNotFoundException;

public class Platform extends Application {
    private ArrayList<Teenager> teenagers;
    private HashMap<Teenager, Teenager> affectation = new HashMap<Teenager, Teenager>();
    private HashMap<Teenager, Teenager> history = new HashMap<Teenager, Teenager>();
    private HashMap<Teenager, Teenager> nonAffectable = new HashMap<Teenager, Teenager>();
    Parent root;
    private FXMLLoader loader = new FXMLLoader();
    private java.net.URL fxmlFileUrl = getClass().getResource("main.fxml");

    @Override
    public void start(Stage stage) throws Exception {
        if (fxmlFileUrl == null) {
            System.out.println("Impossible de charger le fichier fxml");
            System.exit(-1);
        }
        loader.setLocation(fxmlFileUrl);
        root = loader.load();
        root.setStyle("-fx-font-family: 'Noto Color Emoji';");

        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("SAÉ2.01|2.02|Logiciel d'attribution de pairs");
        stage.show();

        setChoiceBoxList();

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
                    for (int i = 1; i < teenagers.size(); i++) {/// A changer avec le graphe @Pierre
                        affectation.put(teenagers.get(i), teenagers.get(i - 1));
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
                importationTextValue
                        .setText("Erreur : Une erreur est survenue lors de la lecture du chemin spécifier.");
                new FileReadingException();

            }
        });

    }

    public void view() {
        System.out.println("début de view");
        TableView viewTab = (TableView) loader.getNamespace().get("viewTab");

        Button viewMainButton = (Button) loader.getNamespace().get("viewMainButton");
        Button viewPriorityDefaultInit = (Button) loader.getNamespace().get("viewPriorityDefaultInit");

        TabPane windowTab = (TabPane) loader.getNamespace().get("windowTab");
        Tab searchTab = (Tab) loader.getNamespace().get("searchTab");

        ChoiceBox viewCountrySelection = (ChoiceBox) loader.getNamespace().get("viewCountrySelection");
        ChoiceBox viewCountryAffectedSelection = (ChoiceBox) loader.getNamespace().get("viewCountryAffectedSelection");

        ObservableList<TeenRow> data = FXCollections.observableArrayList();
        UpdateTab(viewTab, data);
        viewTab.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                if (viewTab.getSelectionModel().getSelectedItem() != null) {
                    TeenRow selectedTeen = (TeenRow) viewTab.getSelectionModel().getSelectedItem();
                    search(selectedTeen.getName(), selectedTeen.getForeName(), selectedTeen.getCountry());
                    windowTab.getSelectionModel().select(searchTab);
                }
            }
        });
        viewMainButton.setOnAction(event -> {
            // La méthode de @Pierre;
            data.clear();
            UpdateTab(viewTab, data);
            viewTab.refresh();
        });
        viewPriorityDefaultInit.setOnAction(event -> {
            viewCountrySelection.setValue("France");
            viewCountrySelection.setValue("Allemagne");
        });

    }

    public void search(String name, String forename, String country) {
        TextField searchNameInput = (TextField) loader.getNamespace().get("searchNameInput");
        TextField searchFirstNameInput = (TextField) loader.getNamespace().get("searchFirstNameInput");
        ChoiceBox searchNationalitySelection = (ChoiceBox) loader.getNamespace().get("searchNationalitySelection");

        Button searchMainButton = (Button) loader.getNamespace().get("searchMainButton");

        Button searchBreakButton = (Button) loader.getNamespace().get("searchBreakButton");
        Button searchNotAssignable = (Button) loader.getNamespace().get("searchNotAssignable");

        Button searchEditButton = (Button) loader.getNamespace().get("searchEditButton");

        TabPane windowTab = (TabPane) loader.getNamespace().get("windowTab");
        Tab editTab = (Tab) loader.getNamespace().get("editTab");

        if (name != null && forename != null && country != null) {
            searchNameInput.setText(name);
            searchFirstNameInput.setText(forename);
            searchNationalitySelection
                    .setValue(Country.emojiToFrenchValue(country));
            searchUpdate(name, forename, country);
        }

        searchMainButton.setOnAction(event -> {
            searchUpdate(searchNameInput.getText(), searchFirstNameInput.getText(),
                    Country.frenchValueToemoji(searchNationalitySelection.getValue().toString()));
        });

        searchBreakButton.setOnAction(event -> {
            Teenager teenager = findTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
            if (teenager != null) {
                Teenager affected = findAffectedTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
                affectation.remove(teenagers);
                affectation.remove(affected);
            }
        });

        searchNotAssignable.setOnAction(event -> {
            Teenager teenager = findTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
            if (teenager != null) {
                Teenager affected = findAffectedTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
                affectation.put(affected, teenager);
                affectation.put(teenager, affected);
            }
        });

        searchEditButton.setOnAction(event -> {
            if (!searchFirstNameInput.getText().isEmpty() && !searchNameInput.getText().isEmpty()) {
                edit(searchNameInput.getText(), searchFirstNameInput.getText(),
                        searchNationalitySelection.getValue().toString());
                windowTab.getSelectionModel().select(editTab);
            } else {
                new EditParametersIsEmptyException();
            }
        });

    }

    public void edit(String name, String forename, String country) {
        TextField editNameInput = (TextField) loader.getNamespace().get("editNameInput");
        TextField editFirstNameInput = (TextField) loader.getNamespace().get("editFirstNameInput");
        ChoiceBox editNationalitySelection = (ChoiceBox) loader.getNamespace().get("editNationalitySelection");

        ChoiceBox editAnimalCompatibleSelection = (ChoiceBox) loader.getNamespace()
                .get("editAnimalCompatibleSelection");
        ChoiceBox editGenderCompatibleSelection = (ChoiceBox) loader.getNamespace()
                .get("editGenderCompatibleSelection");
        ChoiceBox editGenderSelection = (ChoiceBox) loader.getNamespace().get("editGenderSelection");

        CheckBox editNoNutsCheckBox = (CheckBox) loader.getNamespace().get("editNoNutsCheckBox");
        CheckBox editVeganCheckBox = (CheckBox) loader.getNamespace().get("editVeganCheckBox");
        Teenager t = findTeenager(name, forename);
        if (t != null) {
            editNameInput.setText(t.getName());
            editFirstNameInput.setText(t.getForename());
            editNationalitySelection.setValue(t.getCountry().getFrenchValue());

            editAnimalCompatibleSelection.setValue(
                    t.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue().equals("yes") ? "Oui"
                            : t.getRequirements().get(CriterionName.HOST_HAS_ANIMAL).getValue().equals("yes")
                                    ? "Non, j'en ai un"
                                    : "Non");
            editGenderSelection.setValue(
                    t.getRequirements().get(CriterionName.GENDER).getValue().equals("male") ? "Homme"
                            : t.getRequirements().get(CriterionName.GENDER).getValue().equals("female") ? "Femme"
                                    : "Neutre");
            if (t.getRequirements().get(CriterionName.PAIR_GENDER) != null) {
                editGenderCompatibleSelection.setValue(
                        t.getRequirements().get(CriterionName.PAIR_GENDER).getValue().equals("male") ? "Homme"
                                : t.getRequirements().get(CriterionName.PAIR_GENDER).getValue().equals("female")
                                        ? "Femme"
                                        : "Neutre");
            } else {
                editGenderCompatibleSelection.setValue("Neutre");
            }
            if (t.getRequirements().get(CriterionName.HOST_FOOD) != null) {
                String[] food = t.getRequirements().get(CriterionName.HOST_FOOD).getValue().split(",");
                for (String v : food) {
                    if (v.toLowerCase().equals("nonuts")) {
                        editNoNutsCheckBox.setSelected(true);
                    }
                    if (v.toLowerCase().equals("vegetarian")) {
                        editVeganCheckBox.setSelected(true);
                    }
                }
            }
        }

    }

    public Teenager findTeenager(String name, String foreName) {
        for (Teenager t : teenagers) {
            if (t.getName().equals(name) && t.getForename().equals(foreName)) {
                return t;
            }
        }
        return null;
    }

    public Teenager findAffectedTeenager(String name, String foreName) {
        return affectation.get(findTeenager(name, foreName));
    }

    public void UpdateTab(TableView viewTab, ObservableList<TeenRow> data) {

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

        for (Teenager t : teenagers) {
            Teenager a = affectation.get(t);
            if (a != null) {
                data.add(new TeenRow(t.getCountry().getEmoji(), t.getName(), t.getForename(), a.getCountry().getEmoji(),
                        a.getName(), a.getForename()));
            } else {
                data.add(new TeenRow(t.getCountry().getEmoji(), t.getName(), t.getForename()));
            }
        }
        viewTab.setItems(data);
        viewTab.refresh();
    }

    public void searchUpdate(String name, String foreName, String country) {
        Label searchViewName = (Label) loader.getNamespace().get("searchViewName");
        Label searchViewForeName = (Label) loader.getNamespace().get("searchViewForeName");
        Label searchViewNationality = (Label) loader.getNamespace().get("searchViewNationality");
        Label searchViewBirdthDate = (Label) loader.getNamespace().get("searchViewBirdthDate");
        Label searchViewAnnimalsCriterions = (Label) loader.getNamespace().get("searchViewAnnimalsCriterions");
        Label searchViewHobbies = (Label) loader.getNamespace().get("searchViewHobbies");
        Label searchViewFood = (Label) loader.getNamespace().get("searchViewFood");
        Label searchViewGender = (Label) loader.getNamespace().get("searchViewGender");

        Label searchViewNameAffected = (Label) loader.getNamespace().get("searchViewNameAffected");
        Label searchViewForeNameAffected = (Label) loader.getNamespace().get("searchViewForeNameAffected");
        Label searchViewNationalityAffected = (Label) loader.getNamespace().get("searchViewNationalityAffected");
        Label searchViewBirdthDateAffected = (Label) loader.getNamespace().get("searchViewBirdthDateAffected");
        Label searchViewAnnimalsCriterionsAffected = (Label) loader.getNamespace()
                .get("searchViewAnnimalsCriterionsAffected");
        Label searchViewHobbiesAffected = (Label) loader.getNamespace().get("searchViewHobbiesAffected");
        Label searchViewFoodAffected = (Label) loader.getNamespace().get("searchViewFoodAffected");
        Label searchViewGenderAffected = (Label) loader.getNamespace().get("searchViewGenderAffected");

        Teenager teenager = findTeenager(name, foreName);
        if (teenager != null) {
            Teenager affected = findAffectedTeenager(name, foreName);
            if (affected != null) {
                searchViewName.setText("Nom : " + teenager.getName());
                searchViewForeName.setText("Prénom : " + teenager.getForename());
                searchViewNationality.setText("Nationalité : " + teenager.getCountry().getFrenchValue());
                searchViewBirdthDate.setText("Né le : " + teenager.getBirthDate());

                searchViewAnnimalsCriterions.setText(teenager.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY)
                        .getValue()
                        .equals(affected.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue())
                        && teenager.getRequirements().get(CriterionName.HOST_HAS_ANIMAL).getValue()
                                .equals(affected.getRequirements()
                                        .get(CriterionName.HOST_HAS_ANIMAL).getValue())
                                                ? "All\u00E9rgie aux animaux :  ✅"
                                                : " All\u00E9rgie aux animaux : ❌");
                searchViewAnnimalsCriterionsAffected.setText(teenager.getRequirements()
                        .get(CriterionName.GUEST_ANIMAL_ALLERGY)
                        .getValue()
                        .equals(affected.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue())
                        && teenager.getRequirements().get(CriterionName.HOST_HAS_ANIMAL).getValue()
                                .equals(affected.getRequirements()
                                        .get(CriterionName.HOST_HAS_ANIMAL).getValue())
                                                ? "All\u00E9rgie aux animaux :  ✅"
                                                : " All\u00E9rgie aux animaux : ❌");

                searchViewHobbies.setText(teenager.getRequirements().get(CriterionName.HOBBIES)
                        .getValue().equals(affected.getRequirements().get(CriterionName.HOBBIES).getValue())
                                ? "Loisirs :  ✅"
                                : " Loisirs : ❌");
                searchViewHobbiesAffected.setText(teenager.getRequirements().get(CriterionName.HOBBIES)
                        .getValue().equals(affected.getRequirements().get(CriterionName.HOBBIES).getValue())
                                ? "Loisirs :  ✅"
                                : " Loisirs : ❌");

                searchViewFood.setText(teenager.getRequirements().get(CriterionName.GUEST_FOOD)
                        .getValue().equals(affected.getRequirements().get(CriterionName.GUEST_FOOD).getValue())
                        && teenager.getRequirements().get(CriterionName.HOST_FOOD).getValue()
                                .equals(affected.getRequirements()
                                        .get(CriterionName.HOST_FOOD).getValue()) ? "Nourriture :  ✅"
                                                : " Nourriture : ❌");
                searchViewFoodAffected.setText(teenager.getRequirements().get(CriterionName.GUEST_FOOD)
                        .getValue().equals(affected.getRequirements().get(CriterionName.GUEST_FOOD).getValue())
                        && teenager.getRequirements().get(CriterionName.HOST_FOOD).getValue()
                                .equals(affected.getRequirements()
                                        .get(CriterionName.HOST_FOOD).getValue()) ? "Nourriture :  ✅"
                                                : " Nourriture : ❌");

                if (teenager.getRequirements().get(CriterionName.PAIR_GENDER) != null) {
                    searchViewGender.setText(teenager.getRequirements().get(CriterionName.PAIR_GENDER).getValue()
                            .equals(affected.getRequirements().get(CriterionName.GENDER).getValue()) ? " Genre : ✅"
                                    : "Genre : ❌");
                    searchViewGenderAffected
                            .setText(teenager.getRequirements().get(CriterionName.PAIR_GENDER).getValue()
                                    .equals(affected.getRequirements().get(CriterionName.GENDER).getValue())
                                            ? " Genre : ✅"
                                            : "Genre : ❌");
                } else {
                    searchViewGender.setText("Genre : ✅");
                    searchViewGenderAffected.setText("Genre : ✅");

                }

                searchViewNameAffected.setText("Nom : " + affected.getName());
                searchViewForeNameAffected.setText("Prénom : " + affected.getForename());
                searchViewNationalityAffected.setText("Nationalité : " + affected.getCountry().getFrenchValue());
                searchViewBirdthDateAffected.setText("Né le : " + affected.getBirthDate());
            } else {
                new AffectedNotFoundException();
            }
        } else {
            new TeenNotFoundException();
        }
    }

    public void setChoiceBoxList() {
        ChoiceBox viewCountrySelection = (ChoiceBox) loader.getNamespace().get("viewCountrySelection");
        viewCountrySelection.getItems().add(Country.FRANCE.getFrenchValue());
        viewCountrySelection.getItems().add(Country.GERMANY.getFrenchValue());
        viewCountrySelection.getItems().add(Country.ITALY.getFrenchValue());
        viewCountrySelection.getItems().add(Country.SPAIN.getFrenchValue());
        ChoiceBox viewCountryAffectedSelection = (ChoiceBox) loader.getNamespace().get("viewCountryAffectedSelection");
        viewCountryAffectedSelection.getItems().add(Country.FRANCE.getFrenchValue());
        viewCountryAffectedSelection.getItems().add(Country.GERMANY.getFrenchValue());
        viewCountryAffectedSelection.getItems().add(Country.ITALY.getFrenchValue());
        viewCountryAffectedSelection.getItems().add(Country.SPAIN.getFrenchValue());
        ChoiceBox searchNationalitySelection = (ChoiceBox) loader.getNamespace().get("searchNationalitySelection");
        searchNationalitySelection.getItems().add(Country.FRANCE.getFrenchValue());
        searchNationalitySelection.getItems().add(Country.GERMANY.getFrenchValue());
        searchNationalitySelection.getItems().add(Country.ITALY.getFrenchValue());
        searchNationalitySelection.getItems().add(Country.SPAIN.getFrenchValue());

        ChoiceBox editNationalitySelection = (ChoiceBox) loader.getNamespace().get("editNationalitySelection");
        editNationalitySelection.getItems().add(Country.FRANCE.getFrenchValue());
        editNationalitySelection.getItems().add(Country.GERMANY.getFrenchValue());
        editNationalitySelection.getItems().add(Country.ITALY.getFrenchValue());
        editNationalitySelection.getItems().add(Country.SPAIN.getFrenchValue());

        ChoiceBox editAnimalCompatibleSelection = (ChoiceBox) loader.getNamespace()
                .get("editAnimalCompatibleSelection");
        editAnimalCompatibleSelection.getItems().add("Oui");
        editAnimalCompatibleSelection.getItems().add("Non");
        editAnimalCompatibleSelection.getItems().add("Non, j'en ai un");

        ChoiceBox editGenderCompatibleSelection = (ChoiceBox) loader.getNamespace()
                .get("editGenderCompatibleSelection");
        editGenderCompatibleSelection.getItems().add("Homme");
        editGenderCompatibleSelection.getItems().add("Femme");
        editGenderCompatibleSelection.getItems().add("Neutre");

        ChoiceBox editGenderSelection = (ChoiceBox) loader.getNamespace().get("editGenderSelection");
        editGenderSelection.getItems().add("Homme");
        editGenderSelection.getItems().add("Femme");
        editGenderSelection.getItems().add("Neutre");

        viewCountrySelection.setValue("France");
        viewCountryAffectedSelection.setValue("Allemagne");
        searchNationalitySelection.setValue("France");
        editNationalitySelection.setValue("France");

    }

    public static void main(String[] args) {
        Application.launch(args);
    }

}