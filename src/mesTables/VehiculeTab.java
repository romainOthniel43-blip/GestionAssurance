package mesTables;

import java.time.LocalDate;

import ConnexionBase.ConnexionVehicule;
import header.Header;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import mesClasses.Vehicule;

public class VehiculeTab {

    private TableView<Vehicule> tbvVehicule;

    @SuppressWarnings("unchecked")
	public void start(Stage stage) {

        BorderPane root = new BorderPane();
        Scene s = new Scene(root, 900, 500);
        Header header = new Header("Listes des Vehicules");
        header.setStyle("""
                -fx-background-color: #1976D2;
                -fx-text-fill: white;
                -fx-font-size: 18px;
                -fx-font-weight: bold;
                -fx-padding: 15 20 15 20;
                -fx-alignment: center;
                """);
        root.setTop(header);
        stage.setTitle("Table Véhicule");
        stage.setScene(s);

        tbvVehicule = new TableView<>();

        TableColumn<Vehicule, Number> idVehiculeCol =
                new TableColumn<>("Id Véhicule");
        idVehiculeCol.setCellValueFactory(cell ->
                cell.getValue().idVehiculeProperty()
        );

        TableColumn<Vehicule, String> immatriculationCol =
                new TableColumn<>("Immatriculation");
        immatriculationCol.setCellValueFactory(cell ->
                cell.getValue().immatriculationProperty()
        );

        TableColumn<Vehicule, String> modeleCol =
                new TableColumn<>("Modèle");
        modeleCol.setCellValueFactory(cell ->
                cell.getValue().modeleProperty()
        );

        TableColumn<Vehicule, String> typeMoteurCol =
                new TableColumn<>("Type moteur");
        typeMoteurCol.setCellValueFactory(cell ->
                cell.getValue().typeMoteurProperty()
        );

        TableColumn<Vehicule, LocalDate> anneeCol =
                new TableColumn<>("Année");
        anneeCol.setCellValueFactory(cell ->
                new ReadOnlyObjectWrapper<>(cell.getValue().getAnnee())
        );

        TableColumn<Vehicule, Number> prixAchatCol =
                new TableColumn<>("Prix achat");
        prixAchatCol.setCellValueFactory(cell ->
                cell.getValue().prixAchatProperty()
        );

        TableColumn<Vehicule, String> proprietaireCol =
                new TableColumn<>("Propriétaire");
        proprietaireCol.setCellValueFactory(cell ->
                cell.getValue().getProprietaire() != null
                        ? cell.getValue().getProprietaire().nomClientProperty()
                        : new javafx.beans.property.SimpleStringProperty("Inconnu")
        );

        tbvVehicule.getColumns().addAll(
                idVehiculeCol,
                immatriculationCol,
                modeleCol,
                typeMoteurCol,
                anneeCol,
                prixAchatCol,
                proprietaireCol
        );

        tbvVehicule.setItems(
                ConnexionVehicule.getVehiculesFromDb()
        );

        root.setCenter(tbvVehicule);
       
        s.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.show();
    }
}
