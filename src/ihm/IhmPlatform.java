package ihm;

import java.io.File;
import java.net.URL;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

///IHM import : 
import fr.ulille.but.sae2_02.graphes.Arete;
import fr.ulille.but.sae2_02.graphes.CalculAffectation;
import fr.ulille.but.sae2_02.graphes.GrapheNonOrienteValue;
import graph.AffectationUtil;
import ihm.exception.edit.EditAddTeenAlreadyExistException;
import ihm.exception.edit.EditCancelNoTeenFoundException;
import ihm.exception.edit.EditDelteNoTeenFoundException;
import ihm.exception.edit.EditElementsIsEmptyException;
import ihm.exception.edit.EditParametersIsEmptyException;
import ihm.exception.file.FileReadingException;
import ihm.exception.save.SavePathsFileNotExistException;
import ihm.exception.save.SavePathsIsEmptyException;
import ihm.exception.search.AffectedNotFoundException;
import ihm.exception.search.NotAssignableException;
import ihm.exception.search.TeenNotFoundException;
import ihm.exception.selection.PathsIsEmptyException;
import ihm.exception.view.CountrySelectionIsSameException;

//javaFx : 
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

//POO import : 
import poo.Teenager;
import poo.data.DataCSV;
import poo.Country;
import poo.Criterion;
import poo.CriterionName;

import static graph.AffectationUtil.makeAffectation;

public class IhmPlatform extends Application {
    private List<Teenager> teenagers = new ArrayList<>();
    private Map<Teenager, Teenager> affectation = new HashMap<>();
    Parent root;
    // Window :

    @FXML
    TabPane windowTab;

    // Tab Select :

    @FXML
    Button importationOpenFolderButton;
    @FXML
    TextField selectionAddressBarInput;
    @FXML
    ProgressBar importationProgressBar;
    @FXML
    Button importationMainButton;
    @FXML
    Label importationProgressBarValue;
    @FXML
    Label importationTextValue;

    @FXML
    TextField makeAddressBarInput;
    @FXML
    Button makeOpenFolderButton;
    @FXML
    Button makeMainButton;

    // Tab view :
    TableView viewTable;

    @FXML
    Button viewMainButton;
    @FXML
    Button viewPriorityDefaultInit;

    @FXML
    ChoiceBox viewCountrySelection;
    @FXML
    ChoiceBox viewCountryAffectedSelection;

    // Tab Search :
    @FXML
    Tab searchTab;

    @FXML
    TextField searchNameInput;
    @FXML
    TextField searchFirstNameInput;
    @FXML
    ChoiceBox searchNationalitySelection;

    @FXML
    Button searchMainButton;
    @FXML
    Button searchBreakButton;
    @FXML
    Button searchNotAssignable;
    @FXML
    Button searchEditButton;

    @FXML
    Label searchViewName;
    @FXML
    Label searchViewForeName;
    @FXML
    Label searchViewNationality;
    @FXML
    Label searchViewBirthDate;
    @FXML
    Label searchViewAnimalsCriterions;
    @FXML
    Label searchViewHobbies;
    @FXML
    Label searchViewFood;
    @FXML
    Label searchViewGender;

    @FXML
    Label searchViewNameAffected;
    @FXML
    Label searchViewForeNameAffected;
    @FXML
    Label searchViewNationalityAffected;
    @FXML
    Label searchViewBirthDateAffected;
    @FXML
    Label searchViewAnimalsCriterionsAffected;
    @FXML
    Label searchViewHobbiesAffected;
    @FXML
    Label searchViewFoodAffected;
    @FXML
    Label searchViewGenderAffected;

    // Tab edit :
    @FXML
    Tab editTab;
    @FXML
    TextField editNameInput;
    @FXML
    TextField editFirstNameInput;
    @FXML
    ChoiceBox editNationalitySelection;
    @FXML
    DatePicker editBirthDateInput;

    @FXML
    ChoiceBox editAnimalCompatibleSelection;
    @FXML
    ChoiceBox editGenderCompatibleSelection;
    @FXML
    ChoiceBox editGenderSelection;

    @FXML
    CheckBox editNoNutsCheckBox;
    @FXML
    CheckBox editVeganCheckBox;

    @FXML
    TextArea editHobbiesTextArea;

    @FXML
    Button editDeleteButton;
    @FXML
    Button editCancelButton;
    @FXML
    Button editAddButton;
    @FXML
    Button editEditButton;

    // Tab Save :
    @FXML
    Button saveSaveButton;
    @FXML
    Button saveSaveAsButton;

    @FXML
    TextField saveSaveAddressBarInput;

    // Tab Parameters :
    ListView paramaterCriterionPoundListView;

    private FXMLLoader loader = new FXMLLoader();
    private URL fxmlFileUrl = getClass().getResource("IhmPlatform.fxml");

    @Override
    public void start(Stage stage) throws Exception {
        if (fxmlFileUrl == null) {
            System.out.println("Impossible de charger le fichier fxml");
            System.exit(-1);
        }
        loader.setLocation(fxmlFileUrl);
        System.out.println(loader.getLocation());
        root = loader.load();
        root.setStyle("-fx-font-family: 'Noto Color Emoji';");
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("SAÉ2.01|2.02|Logiciel d'attribution de pairs");
        stage.show();
        // Init()
        init();
        setChoiceBoxList();

        ////////////// Launch
        select();
        view();
        search(null, null, null);
        edit(null, null, null);
        save();

    }

    public void init() {
        // Window :
        this.windowTab = (TabPane) loader.getNamespace().get("windowTab");

        // Tab Select :
        this.importationOpenFolderButton = ((Button) loader.getNamespace().get("importationOpenFolderButton"));
        this.selectionAddressBarInput = ((TextField) loader.getNamespace().get("selectionAddressBarInput"));
        this.importationProgressBar = ((ProgressBar) loader.getNamespace().get("importationProgressBar"));
        this.importationMainButton = ((Button) loader.getNamespace().get("importationMainButton"));
        this.importationProgressBarValue = ((Label) loader.getNamespace().get("importationProgressBarValue"));
        this.importationTextValue = ((Label) loader.getNamespace().get("importationTextValue"));

        this.makeAddressBarInput = (TextField) loader.getNamespace().get("makeAddressBarInput");
        this.makeOpenFolderButton = (Button) loader.getNamespace().get("makeOpenFolderButton");
        this.makeMainButton = (Button) loader.getNamespace().get("makeMainButton");

        // Tab View :

        this.viewTable = (TableView) loader.getNamespace().get("viewTable");

        this.viewMainButton = (Button) loader.getNamespace().get("viewMainButton");
        this.viewPriorityDefaultInit = (Button) loader.getNamespace().get("viewPriorityDefaultInit");

        this.viewCountrySelection = (ChoiceBox) loader.getNamespace().get("viewCountrySelection");
        this.viewCountryAffectedSelection = (ChoiceBox) loader.getNamespace().get("viewCountryAffectedSelection");

        // Tab Search :
        this.searchTab = (Tab) loader.getNamespace().get("searchTab");
        this.searchNameInput = (TextField) loader.getNamespace().get("searchNameInput");
        this.searchFirstNameInput = (TextField) loader.getNamespace().get("searchFirstNameInput");
        this.searchNationalitySelection = (ChoiceBox) loader.getNamespace().get("searchNationalitySelection");

        this.searchMainButton = (Button) loader.getNamespace().get("searchMainButton");

        this.searchBreakButton = (Button) loader.getNamespace().get("searchBreakButton");
        this.searchNotAssignable = (Button) loader.getNamespace().get("searchNotAssignable");

        this.searchEditButton = (Button) loader.getNamespace().get("searchEditButton");

        searchViewName = (Label) loader.getNamespace().get("searchViewName");
        searchViewForeName = (Label) loader.getNamespace().get("searchViewForeName");
        searchViewNationality = (Label) loader.getNamespace().get("searchViewNationality");
        searchViewBirthDate = (Label) loader.getNamespace().get("searchViewBirthDate");
        searchViewAnimalsCriterions = (Label) loader.getNamespace().get("searchViewAnimalsCriterions");
        searchViewHobbies = (Label) loader.getNamespace().get("searchViewHobbies");
        searchViewFood = (Label) loader.getNamespace().get("searchViewFood");
        searchViewGender = (Label) loader.getNamespace().get("searchViewGender");
        searchViewNameAffected = (Label) loader.getNamespace().get("searchViewNameAffected");
        searchViewForeNameAffected = (Label) loader.getNamespace().get("searchViewForeNameAffected");
        searchViewNationalityAffected = (Label) loader.getNamespace().get("searchViewNationalityAffected");
        searchViewBirthDateAffected = (Label) loader.getNamespace().get("searchViewBirthDateAffected");
        searchViewAnimalsCriterionsAffected = (Label) loader.getNamespace()
                .get("searchViewAnimalsCriterionsAffected");
        searchViewHobbiesAffected = (Label) loader.getNamespace().get("searchViewHobbiesAffected");
        searchViewFoodAffected = (Label) loader.getNamespace().get("searchViewFoodAffected");
        searchViewGenderAffected = (Label) loader.getNamespace().get("searchViewGenderAffected");

        // Tab edit :
        this.editTab = (Tab) loader.getNamespace().get("editTab");

        this.editNameInput = (TextField) loader.getNamespace().get("editNameInput");
        this.editFirstNameInput = (TextField) loader.getNamespace().get("editFirstNameInput");
        this.editNationalitySelection = (ChoiceBox) loader.getNamespace().get("editNationalitySelection");
        this.editBirthDateInput = (DatePicker) loader.getNamespace().get("editBirthDateInput");

        this.editAnimalCompatibleSelection = (ChoiceBox) loader.getNamespace()
                .get("editAnimalCompatibleSelection");
        this.editGenderCompatibleSelection = (ChoiceBox) loader.getNamespace()
                .get("editGenderCompatibleSelection");
        this.editGenderSelection = (ChoiceBox) loader.getNamespace().get("editGenderSelection");

        this.editNoNutsCheckBox = (CheckBox) loader.getNamespace().get("editNoNutsCheckBox");
        this.editVeganCheckBox = (CheckBox) loader.getNamespace().get("editVeganCheckBox");

        this.editHobbiesTextArea = (TextArea) loader.getNamespace().get("editHobbiesTextArea");

        this.editDeleteButton = (Button) loader.getNamespace().get("editDeleteButton");
        this.editCancelButton = (Button) loader.getNamespace().get("editCancelButton");
        this.editAddButton = (Button) loader.getNamespace().get("editAddButton");
        this.editEditButton = (Button) loader.getNamespace().get("editEditButton");

        // Tab Save :
        this.saveSaveButton = (Button) loader.getNamespace().get("saveSaveButton");
        this.saveSaveAsButton = (Button) loader.getNamespace().get("saveSaveAsButton");
        this.saveSaveAddressBarInput = (TextField) loader.getNamespace().get("saveSaveAddressBarInput");
    }

    public void select() {

        importationOpenFolderButton.setOnAction(event -> {
            final FileChooser dialog = new FileChooser();
            dialog.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Fichier csv", "*.csv"));
            dialog.setTitle("Choisissez un fichier");
            final File directory = dialog.showOpenDialog(importationOpenFolderButton.getScene().getWindow());
            if (directory != null) {
                selectionAddressBarInput.setText(directory.getAbsolutePath());
                saveSaveAddressBarInput.setText(directory.getAbsolutePath());
            }
        });
        importationMainButton.setOnAction(event -> {
            importationProgressBar.setStyle("-fx-accent: #00CED1;");
            importationProgressBar.setProgress(0.25);
            importationProgressBarValue.setText(importationProgressBar.getProgress() * 100 + "%");
            importationTextValue.setText("Vérification des sources...");
            if (!selectionAddressBarInput.getText().isEmpty()) {
                teenagers = new DataCSV(selectionAddressBarInput.getText()).toTeenagers();
                importationProgressBar.setProgress(0.40);
                importationProgressBarValue.setText(importationProgressBar.getProgress() * 100 + "%");
                importationTextValue.setText("Lecture du fichier ...");
                if (teenagers != null) {
                    importationProgressBar.setStyle("-fx-accent: #00CED1;");
                    importationTextValue.setText("Création des affactation...");
                    teenagers = new DataCSV(selectionAddressBarInput.getText()).toTeenagers();
                    importationProgressBar.setProgress(0.75);
                    makeAffectation(Country.FRANCE, Country.GERMANY);
                    importationProgressBar.setProgress(1);
                    importationProgressBarValue.setText(importationProgressBar.getProgress() * 100 + "%");
                    importationTextValue.setText("Fichier charger.");
                    importationProgressBar.setStyle("-fx-accent: #32CD32;");

                    view();
                } else {
                    importationProgressBar.setStyle("-fx-accent: red;");
                    importationTextValue.setText("Erreur : Une erreur est survenue lors de lecture des données.");
                }
            } else {
                importationProgressBar.setStyle("-fx-accent: red;");
                importationTextValue
                        .setText("Erreur : Une erreur est survenue lors de la lecture du chemin spécifier.");
                new FileReadingException();

            }
        });

        makeOpenFolderButton.setOnAction(event -> {
            final FileChooser dialog = new FileChooser();
            dialog.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Fichier csv", "*.csv"));
            dialog.setTitle("Choisissez votre fichier enregistrement");
            final File directory = dialog.showOpenDialog(makeOpenFolderButton.getScene().getWindow());
            if (directory != null) {
                makeAddressBarInput.setText(directory.getAbsolutePath());
                saveSaveAddressBarInput.setText(directory.getAbsolutePath());
            }
        });

        makeMainButton.setOnAction(event -> {
            if (!makeAddressBarInput.getText().isEmpty()) {
                new DataCSV(makeAddressBarInput.getText()).Write(teenagers);
            } else {
                new PathsIsEmptyException();
            }
        });
    }

    public void view() {

        ObservableList<TeenRow> data = FXCollections.observableArrayList();
        UpdateTab(viewTable, data);
        viewTable.setOnMouseClicked(event -> {
            if (event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                if (viewTable.getSelectionModel().getSelectedItem() != null) {
                    TeenRow selectedTeen = (TeenRow) viewTable.getSelectionModel().getSelectedItem();
                    if (!selectedTeen.getAffectedName().equals("N/A")
                            && !selectedTeen.getAffectedForeName().equals("N/A")
                            && !selectedTeen.getAffectedCountry().equals("N/A")) {
                        search(selectedTeen.getName(), selectedTeen.getForeName(), selectedTeen.getCountry());
                        windowTab.getSelectionModel().select(searchTab);
                    } else {
                        search(null, null, null);
                        new PopUpWindow("WARNING", "L'élève n'a pas de correspondant");
                    }

                }
            }
        });
        viewMainButton.setOnAction(event -> {
            affectation.clear();
            affectationRefresh(Country.frenchValueToCountry(viewCountrySelection.getValue().toString()),
                    Country.frenchValueToCountry(viewCountryAffectedSelection.getValue().toString()));

            data.clear();
            UpdateTab(viewTable, data);
            viewTable.refresh();
            if (!viewCountrySelection.getValue().toString()
                    .equals(viewCountryAffectedSelection.getValue().toString())) {
                affectationRefresh(Country.frenchValueToCountry(viewCountrySelection.getValue().toString()),
                        Country.frenchValueToCountry(viewCountryAffectedSelection.getValue().toString()));

                data.clear();
                UpdateTab(viewTable, data);
                viewTable.refresh();
            } else {
                new CountrySelectionIsSameException();
                if (viewCountrySelection.getValue().toString().equals("France")) {
                    viewCountryAffectedSelection.setValue("Allemagne");
                } else {
                    viewCountrySelection.setValue("France");
                }
            }
        });
        viewPriorityDefaultInit.setOnAction(event -> {
            viewCountrySelection.setValue("France");
            viewCountryAffectedSelection.setValue("Allemagne");
        });

    }

    public void search(String name, String forename, String country) {

        if (name != null && forename != null && country != null) {
            searchNameInput.setText(name);
            searchFirstNameInput.setText(forename);
            searchNationalitySelection.setValue(Country.emojiToFrenchValue(country));
            searchUpdate(name, forename, country);
        } else {
            searchNameInput.clear();
            searchFirstNameInput.clear();
            searchNationalitySelection.setValue(Country.FRANCE.getFrenchValue());
        }

        searchMainButton.setOnAction(event -> {
            searchUpdate(searchNameInput.getText(), searchFirstNameInput.getText(),
                    Country.frenchValueToEmoji(searchNationalitySelection.getValue().toString()));
        });

        searchBreakButton.setOnAction(event -> {
            Teenager teenager = findTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
            if (teenager != null) {
                Teenager affected = findAffectedTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
                affectation.remove(teenagers);
                affectation.remove(affected);
                UpdateTab(viewTable, FXCollections.observableArrayList());
                viewTable.refresh();
                new PopUpWindow("INFORMATION", "Le couple à bien été cassé.");

            }
        });

        searchNotAssignable.setOnAction(event -> {
            Teenager teenager = findTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
            if (teenager != null) {
                Teenager affected = findAffectedTeenager(searchNameInput.getText(), searchFirstNameInput.getText());
                affectation.put(affected, teenager);
                affectation.put(teenager, affected);
                new PopUpWindow("INFORMATION", "Le couple \u00E0 bien \u00E9t\u00E9 marqu\u00E9 comme non assignable.");

            } else {
                new NotAssignableException();
            }
        });

        searchEditButton.setOnAction(event -> {
            if (findTeenager(searchNameInput.getText(), searchFirstNameInput.getText()) != null) {
                edit(searchNameInput.getText(), searchFirstNameInput.getText(),
                        searchNationalitySelection.getValue().toString());
            } else {
                new EditParametersIsEmptyException();
            }
            windowTab.getSelectionModel().select(editTab);
        });

    }

    public void edit(String name, String forename, String country) {

        if (name != null && forename != null && findTeenager(name, forename) != null) {
            editShowInformations(findTeenager(name, forename));
        }

        editDeleteButton.setOnAction(event -> {
            Teenager t = findTeenager(editNameInput.getText(), editFirstNameInput.getText());
            if (t != null) {
                ConfirmationWindow confirmationWindow = new ConfirmationWindow(
                        "La suppression d'un élève est définitive.");
                if (confirmationWindow.getIsConfirmed()) {
                    teenagers.remove(t);
                    affectation.remove(t);
                    affectation.remove(findAffectedTeenager(t.getName(), t.getForename()));
                    affectationRefresh(Country.frenchValueToCountry(viewCountrySelection.getValue().toString()),
                            Country.frenchValueToCountry(viewCountryAffectedSelection.getValue().toString()));
                    new PopUpWindow("INFORMATION", "L'élève à bien été supprimer.");

                    editNameInput.clear();
                    editFirstNameInput.clear();
                    editNationalitySelection.setValue(Country.FRANCE.getFrenchValue());
                    editBirthDateInput.setValue(LocalDate.now());
                    editAnimalCompatibleSelection.setValue("Non");
                    editGenderSelection.setValue("Neutre");
                    editGenderCompatibleSelection.setValue("Neutre");
                    editNoNutsCheckBox.setSelected(false);
                    editVeganCheckBox.setSelected(false);
                }
            } else {
                new EditDelteNoTeenFoundException();
            }
        });
        editCancelButton.setOnAction(event -> {
            Teenager t = findTeenager(editNameInput.getText(), editFirstNameInput.getText());
            if (t != null) {
                editShowInformations(t);
                new PopUpWindow("INFORMATION", "Les modification ont été annulées.");
            } else {
                new EditCancelNoTeenFoundException();
            }
        });
        editAddButton.setOnAction(event -> {
            if (!editNameInput.getText().isEmpty() || !editFirstNameInput.getText().isEmpty()) {
                Teenager t = findTeenager(editNameInput.getText(), editFirstNameInput.getText());
                if (t == null) {
                    int id = 0;
                    for (int i = 0; i < teenagers.size(); i++) {
                        if (teenagers.get(i).equals(t)) {
                            id = i;
                        }
                    }
                    Teenager newT = makeNewTeenager(id);
                    teenagers.add(newT);
                    affectationRefresh(Country.frenchValueToCountry(viewCountrySelection.getValue().toString()),
                            Country.frenchValueToCountry(viewCountryAffectedSelection.getValue().toString()));
                    ObservableList<TeenRow> data = FXCollections.observableArrayList();
                    UpdateTab(viewTable, data);
                    viewTable.refresh();
                    new PopUpWindow("INFORMATION", "L'élève à bien été ajouter.");
                } else {
                    new EditAddTeenAlreadyExistException();
                }
            } else {
                new EditElementsIsEmptyException();
            }
        });
        editEditButton.setOnAction(event -> {
            Teenager t = findTeenager(editNameInput.getText(), editFirstNameInput.getText());

            if (t != null) {
                ConfirmationWindow confirmationWindow = new ConfirmationWindow(
                        "Les paramètres précédents seront perdu.");
                if (confirmationWindow.getIsConfirmed()) {
                    Teenager newT = makeNewTeenager(t.getId());
                    affectation.remove(findAffectedTeenager(t.getName(), t.getForename()));
                    affectation.remove(t);
                    teenagers.remove(t);
                    teenagers.add(newT);
                    affectationRefresh(Country.frenchValueToCountry(viewCountrySelection.getValue().toString()),
                            Country.frenchValueToCountry(viewCountryAffectedSelection.getValue().toString()));

                    new PopUpWindow("INFORMATION", "Les modification ont été apportées.");

                }

            } else {
                new EditAddTeenAlreadyExistException();
            }
        });
    }

    public void save() {
        saveSaveButton.setOnAction(event -> {
            if (!saveSaveAddressBarInput.getText().isEmpty()) {
                if (Paths.get(saveSaveAddressBarInput.getText()).toFile().exists()) {
                    new DataCSV(saveSaveAddressBarInput.getText()).Write(teenagers);
                    new PopUpWindow("INFORMATION", "Le fichier a bien été sauvegardé");
                } else {
                    new SavePathsFileNotExistException();
                }
            } else {
                new SavePathsIsEmptyException();
            }
        });
        saveSaveAsButton.setOnAction(event -> {
            final FileChooser dialog = new FileChooser();
            dialog.getExtensionFilters().addAll(
                    new FileChooser.ExtensionFilter("Fichier csv", "*.csv"));
            dialog.setTitle("Choisissez un fichier");
            final File directory = dialog.showOpenDialog(saveSaveAsButton.getScene().getWindow());
            saveSaveAddressBarInput.setText(directory.getAbsolutePath().toString());
            if (!saveSaveAddressBarInput.getText().isEmpty()) {
                if (Paths.get(saveSaveAddressBarInput.getText()).toFile().exists()) {
                    new DataCSV(saveSaveAddressBarInput.getText()).Write(teenagers);
                    new PopUpWindow("INFORMATION", "Le fichier a bien été sauvegardé");
                } else {
                    new SavePathsFileNotExistException();
                }
            } else {
                new SavePathsIsEmptyException();
            }
        });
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
            if (viewCountrySelection.getValue().equals(t.getCountry().getFrenchValue())
                    || viewCountryAffectedSelection.getValue().equals(t.getCountry().getFrenchValue())) {
                if (a != null) {
                    data.add(new TeenRow(t.getCountry().getEmoji(), t.getName(), t.getForename(),
                            a.getCountry().getEmoji(),
                            a.getName(), a.getForename()));
                } else {
                    data.add(new TeenRow(t.getCountry().getEmoji(), t.getName(), t.getForename()));
                }
            }
        }
        viewTab.setItems(data);
        viewTab.refresh();
    }

    public void searchUpdate(String name, String foreName, String country) {

        Teenager teenager = findTeenager(name, foreName);
        if (teenager != null) {
            Teenager affected = findAffectedTeenager(name, foreName);
            if (affected != null) {
                searchViewName.setText("Nom : " + teenager.getName());
                searchViewForeName.setText("Prénom : " + teenager.getForename());
                searchViewNationality.setText("Nationalité : " + teenager.getCountry().getFrenchValue());
                searchViewBirthDate.setText("Né le : " + teenager.getBirthDate());

                searchViewAnimalsCriterions.setText(teenager.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY)
                        .getValue()
                        .equals(affected.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue())
                        && teenager.getRequirements().get(CriterionName.HOST_HAS_ANIMAL).getValue()
                                .equals(affected.getRequirements()
                                        .get(CriterionName.HOST_HAS_ANIMAL).getValue())
                                                ? "Allergie aux animaux :  ✅"
                                                : " Allergie aux animaux : ❌");
                searchViewAnimalsCriterionsAffected.setText(teenager.getRequirements()
                        .get(CriterionName.GUEST_ANIMAL_ALLERGY)
                        .getValue()
                        .equals(affected.getRequirements().get(CriterionName.GUEST_ANIMAL_ALLERGY).getValue())
                        && teenager.getRequirements().get(CriterionName.HOST_HAS_ANIMAL).getValue()
                                .equals(affected.getRequirements()
                                        .get(CriterionName.HOST_HAS_ANIMAL).getValue())
                                                ? "Allergie aux animaux :  ✅"
                                                : " Allergie aux animaux : ❌");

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
                searchViewBirthDateAffected.setText("Né le : " + affected.getBirthDate());
            } else {
                new AffectedNotFoundException();
            }
        } else {
            searchViewName.setText("Nom : ");
            searchViewForeName.setText("Prénom : ");
            searchViewNationality.setText("Nationalité : ");
            searchViewBirthDate.setText("Né le : ");

            searchViewGender.setText("Genre : ");
            searchViewGenderAffected.setText("Genre : ");

            searchViewFood.setText(" Nourriture : ");
            searchViewFoodAffected.setText(" Nourriture : ");

            searchViewNameAffected.setText("Nom : ");
            searchViewForeNameAffected.setText("Prénom : ");
            searchViewNationalityAffected.setText("Nationalité : ");
            searchViewBirthDateAffected.setText("Né le : ");
            new TeenNotFoundException();
        }
    }

    public void setChoiceBoxList() {
        viewCountrySelection.getItems().add(Country.FRANCE.getFrenchValue());
        viewCountrySelection.getItems().add(Country.GERMANY.getFrenchValue());
        viewCountrySelection.getItems().add(Country.ITALY.getFrenchValue());
        viewCountrySelection.getItems().add(Country.SPAIN.getFrenchValue());

        viewCountryAffectedSelection.getItems().add(Country.FRANCE.getFrenchValue());
        viewCountryAffectedSelection.getItems().add(Country.GERMANY.getFrenchValue());
        viewCountryAffectedSelection.getItems().add(Country.ITALY.getFrenchValue());
        viewCountryAffectedSelection.getItems().add(Country.SPAIN.getFrenchValue());

        searchNationalitySelection.getItems().add(Country.FRANCE.getFrenchValue());
        searchNationalitySelection.getItems().add(Country.GERMANY.getFrenchValue());
        searchNationalitySelection.getItems().add(Country.ITALY.getFrenchValue());
        searchNationalitySelection.getItems().add(Country.SPAIN.getFrenchValue());

        editNationalitySelection.getItems().add(Country.FRANCE.getFrenchValue());
        editNationalitySelection.getItems().add(Country.GERMANY.getFrenchValue());
        editNationalitySelection.getItems().add(Country.ITALY.getFrenchValue());
        editNationalitySelection.getItems().add(Country.SPAIN.getFrenchValue());

        editAnimalCompatibleSelection.getItems().add("Oui");
        editAnimalCompatibleSelection.getItems().add("Non");
        editAnimalCompatibleSelection.getItems().add("Non, j'en ai un");

        editGenderCompatibleSelection.getItems().add("Homme");
        editGenderCompatibleSelection.getItems().add("Femme");
        editGenderCompatibleSelection.getItems().add("Neutre");

        editGenderSelection.getItems().add("Homme");
        editGenderSelection.getItems().add("Femme");
        editGenderSelection.getItems().add("Neutre");

        viewCountrySelection.setValue("France");
        viewCountryAffectedSelection.setValue("Allemagne");
        searchNationalitySelection.setValue("France");
        editNationalitySelection.setValue("France");

    }

    public void makeAffectation(Country guestCountry, Country hostCountry) {
        GrapheNonOrienteValue<Teenager> graph = new GrapheNonOrienteValue<>();
        List<Teenager> guestCountryTeens = new ArrayList<>(), tmpGuest = new ArrayList<>();
        List<Teenager> hostCountryTeens = new ArrayList<>(), tmpHost = new ArrayList<>();
        for (Teenager teenager : teenagers) {
            if (teenager.getCountry() == guestCountry)
                tmpGuest.add(teenager);
            else if (teenager.getCountry() == hostCountry)
                tmpHost.add(teenager);
        }
        if (tmpHost.size() != tmpGuest.size()) {
            int i = 0;
            while (i < tmpGuest.size() && i < tmpHost.size()) {
                guestCountryTeens.add(tmpGuest.get(i));
                hostCountryTeens.add(tmpHost.get(i));
                i++;
            }
        }
        for (Teenager teenager : guestCountryTeens) {
            graph.ajouterSommet(teenager);
        }
        for (Teenager teenager : hostCountryTeens) {
            graph.ajouterSommet(teenager);
        }
        for (Teenager guest : guestCountryTeens) {
            for (Teenager host : hostCountryTeens) {
                graph.ajouterArete(host, guest, AffectationUtil.advancedWeight(host, guest));
            }
        }
        CalculAffectation<Teenager> calculAffectationTeens = new CalculAffectation<>(graph, guestCountryTeens,
                hostCountryTeens);
        List<Arete<Teenager>> aretes = calculAffectationTeens.calculerAffectation();
        for (Arete<Teenager> arete : aretes) {
            affectation.put(arete.getExtremite1(), arete.getExtremite2());
        }
    }

    public void editShowInformations(Teenager t) {
        editNameInput.setText(t.getName());
        editFirstNameInput.setText(t.getForename());
        editNationalitySelection.setValue(t.getCountry().getFrenchValue());
        editBirthDateInput.setValue(t.getBirthDate());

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
        if (t.getRequirements().get(CriterionName.HOBBIES) != null) {
            editHobbiesTextArea.setText(t.getRequirements().get(CriterionName.HOBBIES).getValue().replace(',', ' '));
        }
    }

    public Teenager makeNewTeenager(int id) {
        Teenager t = new Teenager(id, editNameInput.getText(), editFirstNameInput.getText(),
                editBirthDateInput.getValue(),
                Country.frenchValueToCountry(editNationalitySelection.getValue().toString()));
        HashMap<CriterionName, Criterion> r = new HashMap<CriterionName, Criterion>();
        r.put(CriterionName.HOST_HAS_ANIMAL,
                editAnimalCompatibleSelection.getValue().toString().equals("Non, j'en ai un")
                        ? new Criterion("yes", "HOST_HAS_ANIMAL")
                        : new Criterion("no", "HOST_HAS_ANIMAL"));
        r.put(CriterionName.GUEST_ANIMAL_ALLERGY,
                editAnimalCompatibleSelection.getValue().toString().equals("Oui")
                        ? new Criterion("yes", "GUEST_ANIMAL_ALLERGY")
                        : new Criterion("no", "GUEST_ANIMAL_ALLERGY"));
        r.put(CriterionName.GENDER,
                editGenderSelection.getValue().toString().equals("Homme")
                        ? new Criterion("male", "GENDER")
                        : editGenderSelection.getValue().toString().equals("Femme")
                                ? new Criterion("female", "GENDER")
                                : new Criterion("other", "GENDER"));

        r.put(CriterionName.PAIR_GENDER,
                editGenderCompatibleSelection.getValue().toString().equals("Homme")
                        ? new Criterion("male", "PAIR_GENDER")
                        : editGenderCompatibleSelection.getValue().toString().equals("Femme")
                                ? new Criterion("female", "PAIR_GENDER")
                                : new Criterion("other", "PAIR_GENDER"));
        if (editNoNutsCheckBox.isSelected() || editVeganCheckBox.isSelected()) {
            String al = editNoNutsCheckBox.isSelected()
                    ? editVeganCheckBox.isSelected() ? "nonuts,vegetarian" : "nonuts"
                    : "vegetarian";
            r.put(CriterionName.GUEST_FOOD, new Criterion(al, "GUEST_FOOD"));
        }

        r.put(CriterionName.HOBBIES,
                new Criterion(editHobbiesTextArea.getText().toLowerCase().replace(' ', ','), "HOBBIES"));

        t.setRequirements(r);
        return t;

    }

    public void affectationRefresh(Country hostCountry, Country guestCountry) {
        makeAffectation(hostCountry, guestCountry);
        for (Arete<Teenager> arete : teenagers) {
            affectation.put(arete.getExtremite1(), arete.getExtremite2());
        }
    }

    public static void main(String[] args) {
        Application.launch(args);
    }
}