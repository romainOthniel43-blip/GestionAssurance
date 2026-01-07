package Interface;

import ConnexionBase.ClientConnexion;
import ConnexionBase.ConnexionSiniAuto;
import header.Header;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesClasses.Client;
import mesClasses.SinistreAuto;

public class Inter_IndemnisationAuto {

    public void start(Stage stage) {

        Header header = new Header("Indemnisation Sinistre Auto");

        BorderPane root = new BorderPane();
        root.setTop(header);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(12);
        grid.setVgap(12);

        ComboBox<Client> cbClient = new ComboBox<>();
        ComboBox<SinistreAuto> cbSinistre = new ComboBox<>();

        Label lblIndemnisation = new Label("-");
        Label lblAppreciation = new Label("-");

        cbClient.setPromptText("Choisir le client");
        cbSinistre.setPromptText("Sinistre auto");

        // Charger clients
        cbClient.setItems(ClientConnexion.getClientsFromDb());

        // Choix client → charger sinistres
        cbClient.valueProperty().addListener((obs, oldC, newC) -> {
            if (newC != null) {

                cbSinistre.setItems(
                    ConnexionSiniAuto.getSinistreAutoByClient(newC.getIdClient())
                );

                lblIndemnisation.setText("-");
                lblAppreciation.setText("-");
            } else {
                cbSinistre.setItems(FXCollections.emptyObservableList());
            }
        });

        // 🎯 CALCUL AUTOMATIQUE
        cbSinistre.valueProperty().addListener((obs, oldS, newS) -> {
            if (newS != null) {

                double ind = newS.calculerIndemnisation();
                String app = newS.appreciation();

                lblIndemnisation.setText(ind + " USD");
                lblAppreciation.setText(app);
            }
        });

        int row = 0;
        grid.add(new Label("Client"), 0, row);
        grid.add(cbClient, 1, row++);

        grid.add(new Label("Sinistre"), 0, row);
        grid.add(cbSinistre, 1, row++);

        grid.add(new Label("Indemnisation"), 0, row);
        grid.add(lblIndemnisation, 1, row++);

        grid.add(new Label("Appréciation"), 0, row);
        grid.add(lblAppreciation, 1, row++);

        root.setCenter(grid);

        Scene scene = new Scene(root, 450, 350);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        stage.setTitle("Indemnisation Auto");
        stage.setScene(scene);
        stage.show();
    }
}
