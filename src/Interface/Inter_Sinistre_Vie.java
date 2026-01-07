package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mesFormulaires.SinistreVieForm;
import mesTables.SinistreVieTab;

public class Inter_Sinistre_Vie {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        Header header = new Header("Sinistre Vie");
        root.setTop(header);

        Button btnDeclarer = new Button("Déclarer un Sinistre");
        Button btnListe    = new Button("Liste des Sinistres");
        Button btnInd = new Button("Indeminsation et Appreciation");

        btnDeclarer.setPrefWidth(250);
        btnListe.setPrefWidth(250);
        btnInd.setPrefWidth(250);

        btnDeclarer.setOnAction(e -> new SinistreVieForm().start(new Stage()));
        btnListe.setOnAction(e -> new SinistreVieTab().start(new Stage()));
        btnInd.setOnAction(e -> new Inter_IndemnisationVie().start(new Stage()));
        
        VBox menuBox = new VBox(20);
        menuBox.getChildren().addAll(btnDeclarer, btnListe, btnInd);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPadding(new Insets(40));

        root.setCenter(menuBox);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(
                getClass().getResource("/application/Application.css").toExternalForm()
        );

        stage.setTitle("Sinistre Vie");
        stage.setScene(scene);
        stage.show();
    }
}
