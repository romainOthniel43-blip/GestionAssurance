package mesFormulaires;

import java.time.LocalDate;

import ConnexionBase.ClientConnexion;
import header.Header;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesAjout.AjoutAssuranceAuto;
import mesAjout.AjoutVehicule;
import mesClasses.Client;
import mesClasses.Vehicule;

public class AutoForm {

    private Vehicule vehiculeSelectionne;

    public void start(Stage stage) {

        Header header = new Header("Formulaire Assurance Auto");
        BorderPane root = new BorderPane();
        root.setTop(header);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        // Champs
        TextField txtIdAssurance = new TextField();
        TextField txtNumeroContrat = new TextField();
        DatePicker dpDateDebut = new DatePicker();
        DatePicker dpDateFin = new DatePicker();
        TextField txtPrimeBase = new TextField();
        TextField txtBonusMalus = new TextField("0");

        // Statut
        ComboBox<String> cbStatut = new ComboBox<>();
        cbStatut.getItems().addAll("Actif", "Suspendu", "Expiré");

        // Client
        ComboBox<Client> cbClient = new ComboBox<>();
        cbClient.setItems(ClientConnexion.getClientsFromDb());
        cbClient.setPromptText("Sélectionner un client");

        // Véhicule (DÉPEND DU CLIENT)
        ComboBox<Vehicule> cbVehicule = new ComboBox<>();
        cbVehicule.setPromptText("Sélectionner un véhicule");

        // Type de couverture
        ComboBox<String> cbTypeCouverture = new ComboBox<>();
        cbTypeCouverture.getItems().addAll("Tiers", "Tous risques");

        cbClient.getSelectionModel().selectedItemProperty().addListener((obs, oldClient, client) -> {
            cbVehicule.getItems().clear();
            vehiculeSelectionne = null;

            if (client != null) {
                AjoutVehicule vehiculeConn = new AjoutVehicule();
                ObservableList<Vehicule> vehicules =
                        vehiculeConn.getVehiculesByClient(client.getIdClient());
                cbVehicule.setItems(vehicules);
            }
        });

        cbVehicule.getSelectionModel().selectedItemProperty().addListener((obs, o, v) -> {
            vehiculeSelectionne = v;
        });

        /* ===========================
           AFFICHAGE PRO DES VEHICULES
           =========================== */
        cbVehicule.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Vehicule v, boolean empty) {
                super.updateItem(v, empty);
                setText(empty || v == null ? null :
                        v.getMarque() + " | " + v.getImmatriculation());
            }
        });
        cbVehicule.setButtonCell(cbVehicule.getCellFactory().call(null));

        // Bouton Enregistrer
        Button btnEnregistrer = new Button("Enregistrer");

        btnEnregistrer.setOnAction(e -> {
            try {
                // Validation
                if (cbClient.getValue() == null ||
                    cbStatut.getValue() == null ||
                    cbTypeCouverture.getValue() == null ||
                    vehiculeSelectionne == null ||
                    dpDateDebut.getValue() == null ||
                    dpDateFin.getValue() == null) {

                    throw new IllegalArgumentException("Veuillez remplir tous les champs obligatoires");
                }

                int idAssurance = Integer.parseInt(txtIdAssurance.getText());
                String numeroContrat = txtNumeroContrat.getText();
                LocalDate dateDebut = dpDateDebut.getValue();
                LocalDate dateFin = dpDateFin.getValue();
                double primeBase = Double.parseDouble(txtPrimeBase.getText());
                double bonusMalus = Double.parseDouble(txtBonusMalus.getText());

                AjoutAssuranceAuto ajout = new AjoutAssuranceAuto();
                ajout.ajouterAssuranceAuto(
                        idAssurance,
                        numeroContrat,
                        dateDebut,
                        dateFin,
                        primeBase,
                        cbStatut.getValue(),
                        cbClient.getValue(),
                        cbTypeCouverture.getValue(),
                        bonusMalus,
                        vehiculeSelectionne
                );

                new Alert(Alert.AlertType.INFORMATION, "✔ Assurance ajoutée").showAndWait();

                // Reset
                txtIdAssurance.clear();
                txtNumeroContrat.clear();
                dpDateDebut.setValue(null);
                dpDateFin.setValue(null);
                txtPrimeBase.clear();
                txtBonusMalus.setText("0");
                cbClient.setValue(null);
                cbStatut.setValue(null);
                cbTypeCouverture.setValue(null);
                cbVehicule.getItems().clear();

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        // Placement
        grid.addRow(0, new Label("Id Assurance :"), txtIdAssurance);
        grid.addRow(1, new Label("N° Contrat :"), txtNumeroContrat);
        grid.addRow(2, new Label("Date Début :"), dpDateDebut);
        grid.addRow(3, new Label("Date Fin :"), dpDateFin);
        grid.addRow(4, new Label("Prime Base :"), txtPrimeBase);
        grid.addRow(5, new Label("Statut :"), cbStatut);
        grid.addRow(6, new Label("Client :"), cbClient);
        grid.addRow(7, new Label("Véhicule :"), cbVehicule);
        grid.addRow(8, new Label("Type Couverture :"), cbTypeCouverture);
        grid.addRow(9, new Label("Bonus / Malus :"), txtBonusMalus);
        grid.add(btnEnregistrer, 1, 10);

        root.setCenter(grid);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(
                getClass().getResource("/application/Application.css").toExternalForm()
        );

        stage.setScene(scene);
        stage.show();
    }
}
