package Interface;

import header.Header;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mesFormulaires.ClientForm;
import mesTables.ClientTable;

public class Inter_Client {

    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        Header header = new Header("Gestion Clients");
        root.setTop(header);

        Button btnClientForm = new Button("Ajouter un client");
        Button btnTabClient = new Button("Liste des clients");

        btnClientForm.setMaxWidth(250);
        btnTabClient.setMaxWidth(250);

        btnClientForm.setOnAction(e -> new ClientForm().start(new Stage()));
        btnTabClient.setOnAction(e -> new ClientTable().start(new Stage()));

        VBox menuBox = new VBox(20, btnClientForm, btnTabClient);
        menuBox.setAlignment(Pos.CENTER);
        menuBox.setPadding(new Insets(40));
        root.setCenter(menuBox);

        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(getClass().getResource("/application/Application.css").toExternalForm());

        stage.setTitle("Gestion Clients");
        stage.setScene(scene);
        stage.show();
    }
}
