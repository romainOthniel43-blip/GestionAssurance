package mesTables;

import ConnexionBase.ClientConnexion;
import header.Header;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import mesClasses.Client;

public class ClientTable {

    private TableView<Client> tbvClient;

    @SuppressWarnings("unchecked")
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Header header = new Header("Liste des Clients");
        header.setStyle("""
                -fx-background-color: #1976D2;
                -fx-text-fill: white;
                -fx-font-size: 18px;
                -fx-font-weight: bold;
                -fx-padding: 15 20 15 20;
                -fx-alignment: center;
                """);
        root.setTop(header);

        tbvClient = new TableView<>();

        TableColumn<Client, Number> idClientCol = new TableColumn<>("Id Client");
        idClientCol.setCellValueFactory(cell -> cell.getValue().idClientProperty());

        TableColumn<Client, String> nomClientCol = new TableColumn<>("Nom");
        nomClientCol.setCellValueFactory(cell -> cell.getValue().nomClientProperty());

        TableColumn<Client, String> prenomClientCol = new TableColumn<>("Prénom");
        prenomClientCol.setCellValueFactory(cell -> cell.getValue().prenomClientProperty());

        TableColumn<Client, String> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(cell -> cell.getValue().genreProperty());

        TableColumn<Client, String> adresseCol = new TableColumn<>("Adresse");
        adresseCol.setCellValueFactory(cell -> cell.getValue().adresseProperty());

        TableColumn<Client, String> telephoneCol = new TableColumn<>("Téléphone");
        telephoneCol.setCellValueFactory(cell -> cell.getValue().telephoneProperty());

        tbvClient.getColumns().addAll(idClientCol, nomClientCol, prenomClientCol,
                genreCol, adresseCol, telephoneCol);

        tbvClient.setItems(ClientConnexion.getClientsFromDb());

        root.setCenter(tbvClient);

        Scene scene = new Scene(root, 900, 600);

        
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        stage.setTitle("Liste des Clients");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
