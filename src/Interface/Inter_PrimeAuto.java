package Interface;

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
import mesClasses.AssuranceAuto;
import mesClasses.Client;
import mesClasses.Vehicule;

public class Inter_PrimeAuto {

    public void start(Stage stage) {

        Header header = new Header("Calcul Prime Assurance Auto");

        BorderPane root = new BorderPane();
        root.setTop(header);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(12);
        grid.setVgap(12);

        // UI
        ComboBox<Client> cbClient = new ComboBox<>();
        ComboBox<Vehicule> cbVehicule = new ComboBox<>();
        ComboBox<AssuranceAuto> cbAssurance = new ComboBox<>();

        Label lblPrime = new Label("-");
        Label lblAppreciation = new Label("-");

        cbClient.setPromptText("Choisir le client");
        cbVehicule.setPromptText("Choisir le véhicule");
        cbAssurance.setPromptText("Assurance");

        // Charger les clients
        cbClient.setItems(ClientConnexion.getClientsFromDb());

        // Quand on choisit un client → charger ses véhicules
        cbClient.valueProperty().addListener((obs, oldC, newC) -> {
            if (newC != null) {
                cbVehicule.setItems(
                    ConnexionVehicule.getVehiculesByClient(newC.getIdClient())
                );
                cbAssurance.setItems(FXCollections.emptyObservableList());
                lblPrime.setText("-");
                lblAppreciation.setText("-");
            }
        });

        // Quand on choisit un véhicule → charger l’assurance
        cbVehicule.valueProperty().addListener((obs, oldV, newV) -> {
            if (newV != null) {
                ObservableList<AssuranceAuto> list =
                        ConnexionAssuAuto.getAssuranceByVehicule(newV.getIdVehicule());

                cbAssurance.setItems(list);
                if (!list.isEmpty()) {
                    cbAssurance.getSelectionModel().select(0);
                }
            }
        });

        // 🎯 CALCUL AUTOMATIQUE PRIME + APPRÉCIATION
        cbAssurance.valueProperty().addListener((obs, oldA, newA) -> {
            if (newA != null) {

                newA.setVehicule(cbVehicule.getValue());

                double prime = newA.calculerPrime();
                String appreciation = newA.appreciation();

                lblPrime.setText(prime + " USD");
                lblAppreciation.setText(appreciation);
            }
        });

        // Layout
        int row = 0;
        grid.add(new Label("Client"), 0, row);
        grid.add(cbClient, 1, row++);

        grid.add(new Label("Véhicule"), 0, row);
        grid.add(cbVehicule, 1, row++);

        grid.add(new Label("Assurance"), 0, row);
        grid.add(cbAssurance, 1, row++);

        grid.add(new Label("Prime calculée"), 0, row);
        grid.add(lblPrime, 1, row++);

        grid.add(new Label("Appréciation"), 0, row);
        grid.add(lblAppreciation, 1, row++);

        root.setCenter(grid);

        Scene scene = new Scene(root, 450, 400);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        stage.setTitle("Prime Assurance Auto");
        stage.setScene(scene);
        stage.show();
    }
}
