package mesFormulaires;

import java.time.LocalDate;

import ConnexionBase.ClientConnexion;
import ConnexionBase.ConnexionAssuVie;
import header.Header;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesAjout.AjoutSinistreVie;
import mesClasses.AssuranceVie;
import mesClasses.Client;

public class SinistreVieForm {

    public void start(Stage stage) {
    	
    	Header header = new Header("Formulaire Assurance Auto");
        BorderPane root = new BorderPane();
        root.setTop(header);
    	
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(12);
        grid.setVgap(12);

        TextField txtIdSinistre = new TextField();
        DatePicker dpDateSinistre = new DatePicker(LocalDate.now());
        TextField txtDescription = new TextField();
        TextField txtMontant = new TextField();
        TextField txtTauxInvalidite = new TextField();

        ComboBox<String> cbStatut = new ComboBox<>();
        cbStatut.setItems(FXCollections.observableArrayList("EN_ATTENTE", "EN_COURS", "CLOTURE"));

        ComboBox<String> cbTypeEvenement = new ComboBox<>();
        cbTypeEvenement.setItems(FXCollections.observableArrayList(
                "Décès naturel", "Décès accidentel",
                "Accident de transport", "Accident domestique",
                "Accident de travail", "Maladie grave"
        ));

        ComboBox<Client> cbClient = new ComboBox<>();
        ComboBox<AssuranceVie> cbAssurance = new ComboBox<>();

        cbClient.setPromptText("Choisir le client");
        cbAssurance.setPromptText("Assurance du client");

        cbClient.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Client item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNomClient());
            }
        });
        cbClient.setButtonCell(cbClient.getCellFactory().call(null));

        cbAssurance.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(AssuranceVie item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNumeroContrat());
            }
        });
        cbAssurance.setButtonCell(cbAssurance.getCellFactory().call(null));

        // Charger clients
        cbClient.setItems(ClientConnexion.getClientsFromDb());

        cbClient.valueProperty().addListener((obs, oldClient, newClient) -> {
            if (newClient != null) {
                ObservableList<AssuranceVie> assurances = ConnexionAssuVie.getAssuranceByClient(newClient.getIdClient());
                cbAssurance.setItems(assurances);
                if (!assurances.isEmpty()) cbAssurance.getSelectionModel().select(0);
            } else {
                cbAssurance.setItems(FXCollections.emptyObservableList());
                cbAssurance.getSelectionModel().clearSelection();
            }
        });

        int row = 0;
        grid.add(new Label("Id Sinistre :"), 0, row);
        grid.add(txtIdSinistre, 1, row++);

        grid.add(new Label("Client :"), 0, row);
        grid.add(cbClient, 1, row++);

        grid.add(new Label("Assurance :"), 0, row);
        grid.add(cbAssurance, 1, row++);

        grid.add(new Label("Date sinistre :"), 0, row);
        grid.add(dpDateSinistre, 1, row++);

        grid.add(new Label("Description :"), 0, row);
        grid.add(txtDescription, 1, row++);

        grid.add(new Label("Montant dommage :"), 0, row);
        grid.add(txtMontant, 1, row++);

        grid.add(new Label("Type événement :"), 0, row);
        grid.add(cbTypeEvenement, 1, row++);

        grid.add(new Label("Taux invalidité :"), 0, row);
        grid.add(txtTauxInvalidite, 1, row++);

        grid.add(new Label("Statut :"), 0, row);
        grid.add(cbStatut, 1, row++);

        Button btnAjouter = new Button("Ajouter Sinistre Vie");
        grid.add(btnAjouter, 1, row);

        btnAjouter.setOnAction(e -> {
            try {
                AssuranceVie assurance = cbAssurance.getValue();
                if (assurance == null) {
                    new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner une assurance valide").show();
                    return;
                }

                AjoutSinistreVie ajout = new AjoutSinistreVie();
                ajout.ajouterSinistreVie(
                        Integer.parseInt(txtIdSinistre.getText()),
                        dpDateSinistre.getValue(),
                        txtDescription.getText(),
                        Double.parseDouble(txtMontant.getText()),
                        cbStatut.getValue(),
                        assurance,
                        cbTypeEvenement.getValue(),
                        Double.parseDouble(txtTauxInvalidite.getText())
                );

                new Alert(Alert.AlertType.INFORMATION, "Sinistre Vie ajouté avec succès").show();

            } catch (NumberFormatException ex) {
                new Alert(Alert.AlertType.ERROR, "Id, Montant et Taux doivent être numériques").show();
            }
        });

        Scene scene = new Scene(grid, 520, 550);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Formulaire Sinistre Vie");
        stage.setScene(scene);
        stage.show();
    }
}
