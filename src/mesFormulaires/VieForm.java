package mesFormulaires;

import ConnexionBase.ClientConnexion;
import header.Header;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import mesAjout.AjoutAssuranceVie;
import mesClasses.Client;

public class VieForm {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Header header = new Header("Formulaire Assurance Vie");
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
        grid.setPadding(new Insets(30));
        grid.setHgap(15);
        grid.setVgap(15);

        TextField idAssuranceField = new TextField();
        TextField numeroContratField = new TextField();
        DatePicker dateDebutPicker = new DatePicker();
        DatePicker dateFinPicker = new DatePicker();
        TextField primeBaseField = new TextField();
        ComboBox<String> cbStatut = new ComboBox<>();
        cbStatut.getItems().addAll("Actif", "Suspendu", "Expiré");
        TextField capitalAssureField = new TextField();
        TextField dureeContratField = new TextField();
        TextField ageAssureField = new TextField();
        TextField beneficiaireField = new TextField();
        TextField tauxInteretField = new TextField();

        ComboBox<Client> clientComboBox = new ComboBox<>();
        clientComboBox.setItems(ClientConnexion.getClientsFromDb());
        clientComboBox.setPromptText("Sélectionner un client");

        clientComboBox.setCellFactory(cb -> new ListCell<>() {
            @Override
            protected void updateItem(Client client, boolean empty) {
                super.updateItem(client, empty);
                setText(empty || client == null ? null : client.getNomClient());
            }
        });

        clientComboBox.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(Client client, boolean empty) {
                super.updateItem(client, empty);
                setText(empty || client == null ? null : client.getNomClient());
            }
        });

        grid.add(new Label("Id Assurance"), 0, 0);
        grid.add(idAssuranceField, 1, 0);

        grid.add(new Label("Numéro Contrat"), 0, 1);
        grid.add(numeroContratField, 1, 1);

        grid.add(new Label("Date Début"), 0, 2);
        grid.add(dateDebutPicker, 1, 2);

        grid.add(new Label("Date Fin"), 0, 3);
        grid.add(dateFinPicker, 1, 3);

        grid.add(new Label("Prime de Base"), 0, 4);
        grid.add(primeBaseField, 1, 4);

        grid.add(new Label("Statut"), 0, 5);
        grid.add(cbStatut , 1, 5);

        grid.add(new Label("Client"), 0, 6);
        grid.add(clientComboBox, 1, 6);

        grid.add(new Label("Capital Assuré"), 0, 7);
        grid.add(capitalAssureField, 1, 7);

        grid.add(new Label("Durée Contrat"), 0, 8);
        grid.add(dureeContratField, 1, 8);

        grid.add(new Label("Âge Assuré"), 0, 9);
        grid.add(ageAssureField, 1, 9);

        grid.add(new Label("Bénéficiaire"), 0, 10);
        grid.add(beneficiaireField, 1, 10);

        grid.add(new Label("Taux d'intérêt (%)"), 0, 11);
        grid.add(tauxInteretField, 1, 11);

        Button btnAjouter = new Button("Ajouter Assurance Vie");
        btnAjouter.setStyle("""
                -fx-background-color: #1E88E5;
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                -fx-padding: 10 20 10 20;
                -fx-background-radius: 8;
                """);
        grid.add(btnAjouter, 1, 12);

        btnAjouter.setOnAction(e -> {
            try {
                Client client = clientComboBox.getValue();
                if (client == null) throw new IllegalArgumentException("Client non sélectionné");

                new AjoutAssuranceVie().ajouterAssuranceVie(
                        Integer.parseInt(idAssuranceField.getText()),
                        numeroContratField.getText(),
                        dateDebutPicker.getValue(),
                        dateFinPicker.getValue(),
                        Double.parseDouble(primeBaseField.getText()),
                        cbStatut.getValue(),
                        client,
                        Double.parseDouble(capitalAssureField.getText()),
                        Integer.parseInt(dureeContratField.getText()),
                        Integer.parseInt(ageAssureField.getText()),
                        beneficiaireField.getText(),
                        Double.parseDouble(tauxInteretField.getText())
                );

                new Alert(Alert.AlertType.INFORMATION,
                        "Assurance Vie ajoutée avec succès !").showAndWait();

                // Clear fields après ajout
                idAssuranceField.clear();
                numeroContratField.clear();
                dateDebutPicker.setValue(null);
                dateFinPicker.setValue(null);
                primeBaseField.clear();
                cbStatut.setValue(null);
                clientComboBox.setValue(null);
                capitalAssureField.clear();
                dureeContratField.clear();
                ageAssureField.clear();
                beneficiaireField.clear();
                tauxInteretField.clear();

            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR,
                        "Erreur : vérifie les champs et la sélection du client").showAndWait();
            }
        });

        root.setCenter(grid);

        Scene scene = new Scene(root, 800, 700);
        try {
            scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        } catch (Exception ex) {
            System.out.println("CSS non trouvé, interface sans style externe.");
        }

        stage.setScene(scene);
        stage.setTitle("Ajouter Assurance Vie");
        stage.show();
    }
}
