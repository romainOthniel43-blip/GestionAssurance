package mesFormulaires;

import java.time.LocalDate;

import ConnexionBase.ClientConnexion;
import ConnexionBase.ConnexionAssuAuto;
import ConnexionBase.ConnexionVehicule;
import header.Header;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesAjout.AjoutSinistreAuto;
import mesClasses.AssuranceAuto;
import mesClasses.Client;
import mesClasses.Vehicule;

public class SinistreAutoForm {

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
        TextField txtDegats = new TextField();
        CheckBox chkResponsable = new CheckBox("Assuré responsable");

        ComboBox<String> cbStatut = new ComboBox<>();
        cbStatut.setItems(FXCollections.observableArrayList("EN_ATTENTE", "EN_COURS", "CLOTURE"));

        ComboBox<String> cbTypeAccident = new ComboBox<>();
        cbTypeAccident.setItems(FXCollections.observableArrayList(
                "Collision", "Renversement", "Incendie", "Vol",
                "Bris_de_glace", "Sortie_de_route", "Accident_materiel"
        ));

        ComboBox<Client> cbClient = new ComboBox<>();
        ComboBox<Vehicule> cbVehicule = new ComboBox<>();
        ComboBox<AssuranceAuto> cbAssurance = new ComboBox<>();

        cbClient.setPromptText("Choisir le client responsable");
        cbVehicule.setPromptText("Choisir le véhicule");
        cbAssurance.setPromptText("Assurance du véhicule");

        // Affichage lisible des véhicules
        cbVehicule.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Vehicule item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getMarque() + " " + item.getModele() + " (" + item.getAnnee().getYear() + ")");
            }
        });
        cbVehicule.setButtonCell(cbVehicule.getCellFactory().call(null));

        // Affichage lisible des assurances
        cbAssurance.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(AssuranceAuto item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getNumeroContrat());
            }
        });
        cbAssurance.setButtonCell(cbAssurance.getCellFactory().call(null));

        // Charger les clients
        cbClient.setItems(ClientConnexion.getClientsFromDb());

        
        cbClient.valueProperty().addListener((obs, oldClient, newClient) -> {
            if (newClient != null) {
                ObservableList<Vehicule> vehicules = ConnexionVehicule.getVehiculesByClient(newClient.getIdClient());
                cbVehicule.setItems(vehicules);
                cbVehicule.getSelectionModel().clearSelection();
                cbAssurance.setItems(FXCollections.emptyObservableList());
            } else {
                cbVehicule.setItems(FXCollections.emptyObservableList());
                cbAssurance.setItems(FXCollections.emptyObservableList());
            }
        });

        
        cbVehicule.valueProperty().addListener((obs, oldVeh, newVeh) -> {
            if (newVeh != null) {
                ObservableList<AssuranceAuto> assurances = ConnexionAssuAuto.getAssuranceByVehicule(newVeh.getIdVehicule());
                if (assurances != null && !assurances.isEmpty()) {
                    cbAssurance.setItems(assurances);
                    cbAssurance.getSelectionModel().select(0);
                } else {
                    cbAssurance.setItems(FXCollections.emptyObservableList());
                    cbAssurance.getSelectionModel().clearSelection();
                }
            } else {
                cbAssurance.setItems(FXCollections.emptyObservableList());
                cbAssurance.getSelectionModel().clearSelection();
            }
        });

        // Layout
        int row = 0;
        grid.add(new Label(" Id Sinistre :"), 0, row);
        grid.add(txtIdSinistre, 1, row++);
        
        grid.add(new Label("Client responsable"), 0, row);
        grid.add(cbClient, 1, row++);

        grid.add(new Label("Véhicule"), 0, row);
        grid.add(cbVehicule, 1, row++);

        grid.add(new Label("Assurance"), 0, row);
        grid.add(cbAssurance, 1, row++);

        grid.add(new Label("Date sinistre"), 0, row);
        grid.add(dpDateSinistre, 1, row++);

        grid.add(new Label("Description"), 0, row);
        grid.add(txtDescription, 1, row++);

        grid.add(new Label("Montant dommage"), 0, row);
        grid.add(txtMontant, 1, row++);

        grid.add(new Label("Statut"), 0, row);
        grid.add(cbStatut, 1, row++);

        grid.add(new Label("Type accident"), 0, row);
        grid.add(cbTypeAccident, 1, row++);

        grid.add(new Label("Dégâts matériels"), 0, row);
        grid.add(txtDegats, 1, row++);

        grid.add(chkResponsable, 1, row++);

        Button btnAjouter = new Button("Ajouter Sinistre");
        grid.add(btnAjouter, 1, row);

        btnAjouter.setOnAction(e -> {
            AssuranceAuto assurance = cbAssurance.getValue();
            if (assurance == null) {
                new Alert(Alert.AlertType.WARNING, "Veuillez sélectionner une assurance valide").show();
                return;
            }
            AjoutSinistreAuto ajout = new AjoutSinistreAuto();
            ajout.ajouterSinistreAuto(
            	    Integer.parseInt(txtIdSinistre.getText()),
            	    dpDateSinistre.getValue(),
            	    txtDescription.getText(),
            	    Double.parseDouble(txtMontant.getText()),
            	    cbStatut.getValue(),
            	    cbAssurance.getValue(),
            	    cbTypeAccident.getValue(),
            	    Double.parseDouble(txtDegats.getText()),
            	    chkResponsable.isSelected()
            );

            System.out.println("Date : " + dpDateSinistre.getValue());
            System.out.println("Client : " + cbClient.getValue());
            System.out.println("Véhicule : " + cbVehicule.getValue());
            System.out.println("Assurance ID : " + assurance.getIdAssurance());
            System.out.println("Responsable : " + chkResponsable.isSelected());
        });

        Scene scene = new Scene(grid, 520, 550);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Formulaire Sinistre Auto");
        stage.setScene(scene);
        stage.show();
    }
}
