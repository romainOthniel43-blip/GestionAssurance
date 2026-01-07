package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mesFormulaires.VehiculeForm;
import mesTables.VehiculeTab;

public class Inter_Vehicule {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Header header = new Header("Gestion Véhicules");
        root.setTop(header);

        Button btnTabVehicule = new Button("Liste des Véhicules");
        Button btnVehicule = new Button("Enregistrer un Véhicule");

        btnTabVehicule.setMaxWidth(220);
        btnVehicule.setMaxWidth(220);

        btnTabVehicule.setOnAction(e -> new VehiculeTab().start(new Stage()));
        btnVehicule.setOnAction(e -> new VehiculeForm().start(new Stage()));

        VBox vbox = new VBox(25, btnTabVehicule, btnVehicule);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(40));
        root.setCenter(vbox);

        Scene scene = new Scene(root, 600, 500);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());
        stage.setTitle("Gestion Véhicules");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
