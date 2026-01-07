package mesTables;

import java.time.LocalDate;

import ConnexionBase.ConnexionAssuVie;
import header.Header;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import mesClasses.AssuranceVie;

public class AssuranceVieTab {

    private TableView<AssuranceVie> tbvAssuranceVie;

    @SuppressWarnings("unchecked")
	public void start(Stage stage) {

        BorderPane root = new BorderPane();
        Scene sc = new Scene(root, 900, 500);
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

        stage.setTitle("Table Assurance Vie");
        stage.setScene(sc);

        tbvAssuranceVie = new TableView<>();

        TableColumn<AssuranceVie, Number> idAssuranceCol = new TableColumn<>("Id Assurance");
        idAssuranceCol.setCellValueFactory(cell -> cell.getValue().idAssuranceProperty());

        TableColumn<AssuranceVie, String> numeroContratCol = new TableColumn<>("N° Contrat");
        numeroContratCol.setCellValueFactory(cell -> cell.getValue().numeroContratProperty());

        TableColumn<AssuranceVie, LocalDate> dateDebutCol = new TableColumn<>("Date Début");
        dateDebutCol.setCellValueFactory(cell -> cell.getValue().dateDebutProperty());

        TableColumn<AssuranceVie, LocalDate> dateFinCol = new TableColumn<>("Date Fin");
        dateFinCol.setCellValueFactory(cell ->cell.getValue().dateFinProperty());

        TableColumn<AssuranceVie, Number> primeBaseCol = new TableColumn<>("Prime Base");
        primeBaseCol.setCellValueFactory(cell -> cell.getValue().primeBaseProperty());

        TableColumn<AssuranceVie, String> statutCol = new TableColumn<>("Statut");
        statutCol.setCellValueFactory(cell -> cell.getValue().statutProperty());

        TableColumn<AssuranceVie, String> nomClientCol = new TableColumn<>("Client");
        nomClientCol.setCellValueFactory(cell -> cell.getValue().nomClientProperty());

        TableColumn<AssuranceVie, Number> capitalAssureCol = new TableColumn<>("Capital assuré");
        capitalAssureCol.setCellValueFactory(cell -> cell.getValue().capitalAssureProperty());

        TableColumn<AssuranceVie, Number> dureeContratCol = new TableColumn<>("Durée contrat");
        dureeContratCol.setCellValueFactory(cell -> cell.getValue().dureeContratProperty());

        TableColumn<AssuranceVie, Number> ageAssureCol = new TableColumn<>("Âge assuré");
        ageAssureCol.setCellValueFactory(cell -> cell.getValue().ageAssureProperty());

        TableColumn<AssuranceVie, String> beneficiaireCol = new TableColumn<>("Bénéficiaire");
        beneficiaireCol.setCellValueFactory(cell -> cell.getValue().beneficiaireProperty());

        TableColumn<AssuranceVie, Number> tauxInteretCol = new TableColumn<>("Taux d'intérêt");
        tauxInteretCol.setCellValueFactory(cell -> cell.getValue().tauxInteretProperty());

        tbvAssuranceVie.getColumns().addAll(idAssuranceCol, numeroContratCol, dateDebutCol,
                dateFinCol, primeBaseCol, statutCol, nomClientCol, capitalAssureCol,
                dureeContratCol, ageAssureCol, beneficiaireCol, tauxInteretCol);

        tbvAssuranceVie.setItems(ConnexionAssuVie.getAssuranceVieFromDb());
        sc.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        root.setCenter(tbvAssuranceVie);
        stage.show();
    }
}
