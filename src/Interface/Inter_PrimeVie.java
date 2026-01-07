package Interface;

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
import mesClasses.AssuranceVie;
import mesClasses.Client;

public class Inter_PrimeVie {

    public void start(Stage stage) {

        Header header = new Header("Calcul Prime Assurance Vie");

        BorderPane root = new BorderPane();
        root.setTop(header);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(12);
        grid.setVgap(12);

        // UI
        ComboBox<Client> cbClient = new ComboBox<>();
        ComboBox<AssuranceVie> cbAssuranceVie = new ComboBox<>();

        Label lblPrime = new Label("-");
        Label lblAppreciation = new Label("-");

        cbClient.setPromptText("Choisir le client");
        cbAssuranceVie.setPromptText("Assurance Vie");

        // Charger clients
        cbClient.setItems(ClientConnexion.getClientsFromDb());

        // Quand on choisit un client → charger ses assurances vie
        cbClient.valueProperty().addListener((obs, oldClient, newClient) -> {
            if (newClient != null) {

                ObservableList<AssuranceVie> assurances =
                        ConnexionAssuVie.getAssuranceByClient(newClient.getIdClient());

                cbAssuranceVie.setItems(assurances);
                cbAssuranceVie.getSelectionModel().clearSelection();

                lblPrime.setText("-");
                lblAppreciation.setText("-");
            } else {
                cbAssuranceVie.setItems(FXCollections.emptyObservableList());
            }
        });

        //  CALCUL AUTOMATIQUE PRIME + APPRÉCIATION
        cbAssuranceVie.valueProperty().addListener((obs, oldAssu, newAssu) -> {
            if (newAssu != null) {

                double prime = newAssu.calculerPrime();
                String appreciation = newAssu.appreciation();

                lblPrime.setText(prime + " USD");
                lblAppreciation.setText(appreciation);
            } else {
                lblPrime.setText("-");
                lblAppreciation.setText("-");
            }
        });

        // Layout
        int row = 0;
        grid.add(new Label("Client"), 0, row);
        grid.add(cbClient, 1, row++);

        grid.add(new Label("Assurance Vie"), 0, row);
        grid.add(cbAssuranceVie, 1, row++);

        grid.add(new Label("Prime calculée"), 0, row);
        grid.add(lblPrime, 1, row++);

        grid.add(new Label("Appréciation"), 0, row);
        grid.add(lblAppreciation, 1, row++);

        root.setCenter(grid);

        Scene scene = new Scene(root, 450, 350);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        stage.setTitle("Prime Assurance Vie");
        stage.setScene(scene);
        stage.show();
    }
}
