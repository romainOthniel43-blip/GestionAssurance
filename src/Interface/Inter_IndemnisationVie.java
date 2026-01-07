package Interface;

import ConnexionBase.ClientConnexion;
import ConnexionBase.ConnexionSiniVie;
import header.Header;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesClasses.Client;
import mesClasses.SinistreVie;

public class Inter_IndemnisationVie {

    public void start(Stage stage) {

        Header header = new Header("Indemnisation Sinistre Vie");

        BorderPane root = new BorderPane();
        root.setTop(header);

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(12);
        grid.setVgap(12);

        ComboBox<Client> cbClient = new ComboBox<>();
        ComboBox<SinistreVie> cbSinistre = new ComboBox<>();

        Label lblIndemnisation = new Label("-");
        Label lblAppreciation = new Label("-");

        cbClient.setPromptText("Choisir le client");
        cbSinistre.setPromptText("Sinistre vie");

        cbClient.setItems(ClientConnexion.getClientsFromDb());

        cbClient.valueProperty().addListener((obs, oldC, newC) -> {
            if (newC != null) {
                cbSinistre.setItems(ConnexionSiniVie.getSinistreVieByClient(newC.getIdClient()));
                lblIndemnisation.setText("-");
                lblAppreciation.setText("-");
            } else {
                cbSinistre.setItems(FXCollections.emptyObservableList());
            }
        });

        cbSinistre.valueProperty().addListener((obs, oldS, newS) -> {
            if (newS != null) {

                double indemnisation = newS.calculerIndemnisation();
                String appreciation = newS.appreciation();

                lblIndemnisation.setText(indemnisation + " USD");
                lblAppreciation.setText(appreciation);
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
        stage.setTitle("Indemnisation Vie");
        stage.setScene(scene);
        stage.show();
    }
}
