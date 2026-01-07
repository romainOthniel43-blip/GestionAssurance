package mesFormulaires;

import java.time.LocalDate;

import ConnexionBase.ClientConnexion;
import header.Header;
import javafx.collections.FXCollections;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesAjout.AjoutVehicule;
import mesClasses.Client;

public class VehiculeForm {

    public void start(Stage stage) {

        Header header = new Header("Formulaire Véhicule");
        BorderPane root = new BorderPane();
        root.setTop(header);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField txtIdVehicule = new TextField();
        TextField txtImmatriculation = new TextField();
        TextField txtMarque = new TextField();
        TextField txtModele = new TextField();
        ComboBox<String> cbTypeMoteur = new ComboBox<>();
        cbTypeMoteur.setItems(FXCollections.observableArrayList(
                "Essence",
                "Dièsel"
        ));
        TextField txtAnnee = new TextField();
        TextField txtPrixAchat = new TextField();

        ComboBox<Client> cbProprietaire = new ComboBox<>();
        cbProprietaire.setItems(ClientConnexion.getClientsFromDb());
        cbProprietaire.setPromptText("Sélectionner un client");

        Button btnEnregistrer = new Button("Enregistrer");

        btnEnregistrer.setOnAction(e -> {
            try {
                if (cbProprietaire.getValue() == null) {
                    throw new IllegalArgumentException("Sélectionnez le propriétaire");
                }

                int idVehicule = Integer.parseInt(txtIdVehicule.getText());
                int annee = Integer.parseInt(txtAnnee.getText());
                double prixAchat = Double.parseDouble(txtPrixAchat.getText());

                LocalDate dateAnnee = LocalDate.of(annee, 1, 1);

                AjoutVehicule ajout = new AjoutVehicule();
                ajout.ajouterVehicule(
                        idVehicule,
                        txtImmatriculation.getText(),
                        txtMarque.getText(),
                        txtModele.getText(),
                        cbTypeMoteur.getValue(),
                        dateAnnee,
                        prixAchat,
                        cbProprietaire.getValue()
                );

                new Alert(Alert.AlertType.INFORMATION, "✔ Véhicule ajouté").showAndWait();

                txtIdVehicule.clear();
                txtImmatriculation.clear();
                txtMarque.clear();
                txtModele.clear();
                cbTypeMoteur.setValue(null);
                txtAnnee.clear();
                txtPrixAchat.clear();
                cbProprietaire.setValue(null);

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        grid.addRow(0, new Label("Id Véhicule :"), txtIdVehicule);
        grid.addRow(1, new Label("Immatriculation :"), txtImmatriculation);
        grid.addRow(2, new Label("Marque :"), txtMarque);
        grid.addRow(3, new Label("Modèle :"), txtModele);
        grid.addRow(4, new Label("Type moteur :"), cbTypeMoteur);
        grid.addRow(5, new Label("Année :"), txtAnnee);
        grid.addRow(6, new Label("Prix achat :"), txtPrixAchat);
        grid.addRow(7, new Label("Propriétaire :"), cbProprietaire);
        grid.add(btnEnregistrer, 1, 8);

        root.setCenter(grid);
        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setScene(scene);
        stage.show();
    }
}
