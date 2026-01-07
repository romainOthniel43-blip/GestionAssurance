package mesTables;

import java.time.LocalDate;

import ConnexionBase.ConnexionSiniAuto;
import header.Header;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.beans.property.SimpleStringProperty;
import mesClasses.SinistreAuto;

public class SinistreAutoTab {

    private TableView<SinistreAuto> tbvSinistreAuto;

    @SuppressWarnings("unchecked")
    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        Scene scene = new Scene(root, 900, 500);
        Header header = new Header("Gestion Clients");
        header.setStyle("""
                -fx-background-color: #1976D2;
                -fx-text-fill: white;
                -fx-font-size: 18px;
                -fx-font-weight: bold;
                -fx-padding: 15 20 15 20;
                -fx-alignment: center;
                """);
        root.setTop(header);

        stage.setTitle("Table Sinistre Automobile");
        stage.setScene(scene);

        tbvSinistreAuto = new TableView<>();

        TableColumn<SinistreAuto, Number> idSinistreCol =
                new TableColumn<>("idSinistre");
        idSinistreCol.setCellValueFactory(cell ->
                cell.getValue().getIdSinistre());

        TableColumn<SinistreAuto, LocalDate> dateSinistreCol =
                new TableColumn<>("dateSinistre");
        dateSinistreCol.setCellValueFactory(cell ->
                cell.getValue().getDateSinistre());

        TableColumn<SinistreAuto, String> descriptionCol =
                new TableColumn<>("description");
        descriptionCol.setCellValueFactory(cell ->
                cell.getValue().getDescription());

        TableColumn<SinistreAuto, Number> montantDommageCol =
                new TableColumn<>("montantDommage");
        montantDommageCol.setCellValueFactory(cell ->
                cell.getValue().getMontantDommage());

        TableColumn<SinistreAuto, String> statutCol =
                new TableColumn<>("statut");
        statutCol.setCellValueFactory(cell ->
                cell.getValue().getStatut());

        TableColumn<SinistreAuto, String> typeAccidentCol =
                new TableColumn<>("typeAccident");
        typeAccidentCol.setCellValueFactory(cell ->
                cell.getValue().typeAccidentProperty());

        TableColumn<SinistreAuto, Number> degatsMaterielsCol =
                new TableColumn<>("degatsMateriels");
        degatsMaterielsCol.setCellValueFactory(cell ->
                cell.getValue().degatsMaterielsProperty());

        TableColumn<SinistreAuto, Boolean> responsableCol =
                new TableColumn<>("responsable");
        responsableCol.setCellValueFactory(cell ->
                cell.getValue().responsableProperty());

        TableColumn<SinistreAuto, String> assuranceCol =
                new TableColumn<>("Assurance");
        assuranceCol.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getNumeroContrat()));

        tbvSinistreAuto.getColumns().addAll(
                idSinistreCol,
                dateSinistreCol,
                descriptionCol,
                montantDommageCol,
                statutCol,
                typeAccidentCol,
                degatsMaterielsCol,
                responsableCol,
                assuranceCol
        );

        tbvSinistreAuto.setItems(
                ConnexionSiniAuto.getSinistreAutoFromDb()
        );

        root.setCenter(tbvSinistreAuto);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.show();
    }
}
