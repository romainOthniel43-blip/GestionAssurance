package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Type {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        Header header = new Header("Choix du type d’assurance");
        root.setTop(header);

        Button btnAuto = new Button("Assurance Auto");
        Button btnVie = new Button("Assurance Vie");

        btnAuto.setMaxWidth(220);
        btnVie.setMaxWidth(220);

        btnAuto.setOnAction(e -> new Inter_Ass_Auto().start(new Stage()));
        btnVie.setOnAction(e -> new Inter_Ass_Vie().start(new Stage()));

        VBox box = new VBox(25, btnAuto, btnVie);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(40));
        root.setCenter(box);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Choix Assurance");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}
