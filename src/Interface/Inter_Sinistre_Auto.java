package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mesFormulaires.SinistreAutoForm;
import mesTables.SinistreAutoTab;

public class Inter_Sinistre_Auto {

    public void start(Stage stage) {
        BorderPane root = new BorderPane();

        Header header = new Header("Sinistre Auto");
        root.setTop(header);

        Button btnListeSinistres = new Button("Liste des Sinistres");
        Button btnDeclarer       = new Button("Déclarer un Sinistre");
        Button btnInd = new Button("Indeminsation et Appreciation");
        
        btnListeSinistres.setPrefWidth(250);
        btnDeclarer.setPrefWidth(250);
        btnInd.setPrefWidth(250);
        
        btnListeSinistres.setOnAction(e ->
                new SinistreAutoTab().start(new Stage())
        );

        btnDeclarer.setOnAction(e ->
                new SinistreAutoForm().start(new Stage())
        );
        btnInd.setOnAction(e -> new Inter_IndemnisationAuto().start(new Stage()));

        VBox menuBox = new VBox(20);
        menuBox.getChildren().addAll(btnListeSinistres, btnDeclarer, btnInd);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPadding(new Insets(40));

        root.setCenter(menuBox);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(
                getClass().getResource("/application/Application.css").toExternalForm()
        );

        stage.setTitle("Sinistre Auto");
        stage.setScene(scene);
        stage.show();
    }
}
