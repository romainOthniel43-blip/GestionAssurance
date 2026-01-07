package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Choix {
	public void start(Stage stage) {

        Header header = new Header("Gestion Assurance");

        Button btnClient = new Button("Enregistrer un client");
        Button btnAssurance = new Button("Souscrire une assurance");
        Button btnSinistre = new Button("Déclarer un sinistre");
  
        btnClient.setMaxWidth(250);
        btnAssurance.setMaxWidth(250);
        btnSinistre.setMaxWidth(250);

        btnClient.setOnAction(e -> new Inter_Client().start(new Stage()));
        btnAssurance.setOnAction(e -> new Type().start(new Stage()));
        btnSinistre.setOnAction(e -> new Choix_Sinistre().start(new Stage()));
        
        VBox menuBox = new VBox(20, btnClient, btnAssurance, btnSinistre);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPadding(new Insets(30));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(menuBox);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Application Assurance");
        stage.setScene(scene);
        stage.show();
    }
}
