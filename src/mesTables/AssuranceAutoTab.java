package mesTables;

import java.time.LocalDate;

import ConnexionBase.ConnexionAssuAuto;
import header.Header;
import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import mesClasses.AssuranceAuto;
import mesClasses.Vehicule;

public class AssuranceAutoTab {

    private TableView<AssuranceAuto> tbvAssuranceAuto;

    @SuppressWarnings("unchecked")
	public void start(Stage stage) {

        BorderPane root = new BorderPane();
        Scene sc = new Scene(root, 900, 500);

        Header header = new Header("Table Assurance Auto");
        root.setTop(header);

        stage.setTitle("Table Assurance Automobile");

        tbvAssuranceAuto = new TableView<>();

        TableColumn<AssuranceAuto, Number> idAssuranceCol = new TableColumn<>("Id Assurance");
        idAssuranceCol.setCellValueFactory(cell -> cell.getValue().idAssuranceProperty());

        TableColumn<AssuranceAuto, String> numeroContratCol = new TableColumn<>("N° Contrat");
        numeroContratCol.setCellValueFactory(cell -> cell.getValue().numeroContratProperty());

        TableColumn<AssuranceAuto, LocalDate> dateDebutCol = new TableColumn<>("Date Début");
        dateDebutCol.setCellValueFactory(cell ->new ReadOnlyObjectWrapper<>(cell.getValue().getDateDebut()));


        TableColumn<AssuranceAuto, LocalDate> dateFinCol = new TableColumn<>("Date Fin");
        dateFinCol.setCellValueFactory(cell ->new ReadOnlyObjectWrapper<>(cell.getValue().getDateFin()));

        TableColumn<AssuranceAuto, Number> primeBaseCol = new TableColumn<>("Prime Base");
        primeBaseCol.setCellValueFactory(cell -> cell.getValue().primeBaseProperty());

        TableColumn<AssuranceAuto, String> statutCol = new TableColumn<>("Statut");
        statutCol.setCellValueFactory(cell -> cell.getValue().statutProperty());

        TableColumn<AssuranceAuto, String> nomClientCol = new TableColumn<>("Client");
        nomClientCol.setCellValueFactory(cell -> cell.getValue().nomClientProperty());

        TableColumn<AssuranceAuto, String> typeCouvertureCol = new TableColumn<>("Type Couverture");
        typeCouvertureCol.setCellValueFactory(cell -> cell.getValue().typeCouvertureProperty());

        TableColumn<AssuranceAuto, Number> bonusMalusCol = new TableColumn<>("Bonus / Malus");
        bonusMalusCol.setCellValueFactory(cell -> cell.getValue().bonusMalusProperty());

        TableColumn<AssuranceAuto, Vehicule> vehiculeCol = new TableColumn<>("Véhicule");
        vehiculeCol.setCellValueFactory(cell -> new ReadOnlyObjectWrapper<>(cell.getValue().getVehicule()));

        tbvAssuranceAuto.getColumns().addAll(
                idAssuranceCol,
                numeroContratCol,
                dateDebutCol,
                dateFinCol,
                primeBaseCol,
                statutCol,
                nomClientCol,
                typeCouvertureCol,
                bonusMalusCol,
                vehiculeCol
        );

        tbvAssuranceAuto.setItems(ConnexionAssuAuto.getAssuranceAutoFromDb());
        root.setCenter(tbvAssuranceAuto);
        sc.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        stage.setScene(sc);
        stage.show();
    }
}
