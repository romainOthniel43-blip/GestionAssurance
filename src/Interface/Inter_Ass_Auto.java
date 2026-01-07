package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mesFormulaires.AutoForm;
import mesTables.AssuranceAutoTab;

public class Inter_Ass_Auto {

    public void start(Stage stage) {

        Header header = new Header("Gestion Assurance Auto");

        Button btnVehi = new Button("Véhicule");
        Button btnTabAssuAuto = new Button("Liste des Assurances Auto");
        Button btnAuto = new Button("Souscrire une Assurance Auto");
        Button btnPrime = new Button("Prime et Appreciation");

        btnVehi.setMaxWidth(250);
        btnTabAssuAuto.setMaxWidth(250);
        btnAuto.setMaxWidth(250);
        btnPrime.setMaxWidth(250);
        

        btnVehi.setOnAction(e -> new Inter_Vehicule().start(new Stage()));
        btnTabAssuAuto.setOnAction(e -> new AssuranceAutoTab().start(new Stage()));
        btnAuto.setOnAction(e -> new AutoForm().start(new Stage()));
        btnPrime.setOnAction(e -> new Inter_PrimeAuto().start(new Stage()));
        
        VBox menuBox = new VBox(20, btnVehi, btnTabAssuAuto, btnAuto, btnPrime);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPadding(new Insets(30));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(menuBox);
       

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Assurance Auto");
        stage.setScene(scene);
        stage.show();
    }
}
