package mesTables;

import java.time.LocalDate;

import ConnexionBase.ConnexionSiniVie;
import header.Header;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleObjectProperty;
import mesClasses.SinistreVie;

public class SinistreVieTab {

    private TableView<SinistreVie> tbvSinistreVie;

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
        stage.setTitle("Table Sinistre Vie");
        stage.setScene(scene);

        tbvSinistreVie = new TableView<>();

        TableColumn<SinistreVie, Number> idSinistreCol = new TableColumn<>("ID Sinistre");
        idSinistreCol.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue().getIdSinistre().get())
        );

        TableColumn<SinistreVie, LocalDate> dateSinistreCol = new TableColumn<>("Date Sinistre");
        dateSinistreCol.setCellValueFactory(cell ->
                new SimpleObjectProperty<>(cell.getValue().getDateSinistre().getValue())
        );

        TableColumn<SinistreVie, String> descriptionCol = new TableColumn<>("Description");
        descriptionCol.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getDescription().get())
        );

        TableColumn<SinistreVie, Number> montantDommageCol = new TableColumn<>("Montant Dommage");
        montantDommageCol.setCellValueFactory(cell ->
                new SimpleDoubleProperty(cell.getValue().getMontantDommage().get())
        );

        TableColumn<SinistreVie, String> statutCol = new TableColumn<>("Statut");
        statutCol.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue().getStatut().get())
        );

        TableColumn<SinistreVie, String> typeEvenementCol = new TableColumn<>("Type Événement");
        typeEvenementCol.setCellValueFactory(cell ->
                cell.getValue().typeEvenementProperty()
        );

        TableColumn<SinistreVie, Number> tauxInvaliditeCol = new TableColumn<>("Taux Invalidité");
        tauxInvaliditeCol.setCellValueFactory(cell ->
                new SimpleDoubleProperty(cell.getValue().getTauxInvalidite())
        );

        TableColumn<SinistreVie, String> assuranceCol = new TableColumn<>("N° Contrat");
        assuranceCol.setCellValueFactory(cell -> {
            if (cell.getValue().getAssuranceVie() != null) {
                return new SimpleStringProperty(cell.getValue().getAssuranceVie().getNumeroContrat());
            } else {
                return new SimpleStringProperty("");
            }
        });

        tbvSinistreVie.getColumns().addAll(
                idSinistreCol,
                dateSinistreCol,
                descriptionCol,
                montantDommageCol,
                statutCol,
                typeEvenementCol,
                tauxInvaliditeCol,
                assuranceCol
        );

        tbvSinistreVie.setItems(
                ConnexionSiniVie.getSinistreVieFromDb()
        );

        root.setCenter(tbvSinistreVie);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.show();
    }
}
