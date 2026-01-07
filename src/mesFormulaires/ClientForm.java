package mesFormulaires;

import header.Header;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesAjout.AjouterClient;

public class ClientForm {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Header header = new Header("Formulaire Client");
        header.setStyle("""
                -fx-background-color: #1976D2;
                -fx-text-fill: white;
                -fx-font-size: 18px;
                -fx-font-weight: bold;
                -fx-padding: 15 20 15 20;
                -fx-alignment: center;
                """);
        root.setTop(header);

        GridPane grid = new GridPane();
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(30));

        TextField txtIdClient = new TextField();
        TextField txtNomClient = new TextField();
        TextField txtPrenomClient = new TextField();
        ComboBox<String> cbGenre = new ComboBox<>();
        cbGenre.getItems().addAll("M", "F");
        TextField txtAdresse = new TextField();
        TextField txtTelephone = new TextField();

        Button btnEnregistrer = new Button("Enregistrer");
        btnEnregistrer.setStyle("""
                -fx-background-color: #1E88E5;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                -fx-padding: 10 20 10 20;
                -fx-background-radius: 8;
                """);
        btnEnregistrer.setMaxWidth(Double.MAX_VALUE);

        btnEnregistrer.setOnAction(e -> {
            try {
                int idClient = Integer.parseInt(txtIdClient.getText());

                if (cbGenre.getValue() == null) {
                    throw new IllegalArgumentException("Sélectionnez le genre");
                }

                AjouterClient ajout = new AjouterClient();
                ajout.ajouterClient(idClient, txtNomClient.getText(), txtPrenomClient.getText(),
                        cbGenre.getValue(), txtAdresse.getText(), txtTelephone.getText());

                new Alert(Alert.AlertType.INFORMATION, "✔ Client ajouté").showAndWait();

                txtIdClient.clear();
                txtNomClient.clear();
                txtPrenomClient.clear();
                cbGenre.setValue(null);
                txtAdresse.clear();
                txtTelephone.clear();

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        grid.addRow(0, new Label("Id Client :"), txtIdClient);
        grid.addRow(1, new Label("Nom :"), txtNomClient);
        grid.addRow(2, new Label("Prénom :"), txtPrenomClient);
        grid.addRow(3, new Label("Genre :"), cbGenre);
        grid.addRow(4, new Label("Adresse :"), txtAdresse);
        grid.addRow(5, new Label("Téléphone :"), txtTelephone);
        grid.add(btnEnregistrer, 1, 6);

        root.setCenter(grid);
        root.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        stage.setTitle("Ajouter Client");
        stage.setScene(new Scene(root, 900, 600));
        stage.setResizable(false);
        stage.show();
    }
}
