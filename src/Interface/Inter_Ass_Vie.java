package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mesFormulaires.VieForm;
import mesTables.AssuranceVieTab;

public class Inter_Ass_Vie {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        Header header = new Header("Gestion Assurance Vie");
        root.setTop(header);

        Button btnTabAssuVie = new Button("Liste des Assurances Vie");
        Button btnVie = new Button("Souscrire une Assurance Vie");
        Button btnPrime = new Button("Prime et Appreciation");
        
        btnTabAssuVie.setMaxWidth(250);
        btnVie.setMaxWidth(250);
        btnPrime.setMaxWidth(250);
        
        btnTabAssuVie.setOnAction(e -> new AssuranceVieTab().start(new Stage()));
        btnVie.setOnAction(e -> new VieForm().start(new Stage()));
        btnPrime.setOnAction(e -> new Inter_PrimeVie().start(new Stage()));
        
        VBox menuBox = new VBox(20, btnTabAssuVie, btnVie, btnPrime);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPadding(new Insets(40));
        root.setCenter(menuBox);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Assurance Vie");
        stage.setScene(scene);
        stage.show();
    }
}
