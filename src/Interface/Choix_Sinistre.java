package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Choix_Sinistre {

    public void start(Stage stage) {
        Header header = new Header("Choix du type de Sinistre");
        Button btnAuto = new Button("Sinistre Auto");
        Button btnVie  = new Button("Sinistre Vie");



        btnAuto.setPrefWidth(220);
        btnVie.setPrefWidth(220);

        btnAuto.setOnAction(e ->
                new Inter_Sinistre_Auto().start(new Stage())
        );

        btnVie.setOnAction(e ->
                new Inter_Sinistre_Vie().start(new Stage())
        );

        VBox centerBox = new VBox(25);
        centerBox.getChildren().addAll(btnAuto, btnVie);
        centerBox.setAlignment(Pos.CENTER);
        centerBox.setPadding(new Insets(40));

        BorderPane root = new BorderPane();
        root.setTop(header);
        root.setCenter(centerBox);
       

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Choix Sinistre");
        stage.setScene(scene);
        stage.show();
    }
}
