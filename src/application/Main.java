package application;

import Interface.Choix;
import header.Header;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage primaryStage) {

        // Layout principal
        BorderPane root = new BorderPane();

        // Header
        Header header = new Header("Bienvenue dans le Gestionnaire d'Assurances");
        root.setTop(header);

        // Image de fond
        Image image = new Image(getClass().getResource("/images/log.jpg").toExternalForm());
        ImageView background = new ImageView(image);
        background.setFitWidth(600);
        background.setFitHeight(600);
        background.setPreserveRatio(false);

        // Bouton Explorer
        Button btnExplorer = new Button("Explorer");

        btnExplorer.setOnAction(e -> {Stage newStage = new Stage();new Choix().start(newStage);});

        // Spacer pour pousser le bouton vers le bas
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        // VBox contenant le bouton en bas
        VBox vbox = new VBox(spacer, btnExplorer);
        vbox.setAlignment(Pos.BOTTOM_CENTER);
        vbox.setPadding(new Insets(0, 0, 100, 0)); // marge du bas

        // StackPane pour superposer image + bouton
        StackPane centerPane = new StackPane();
        centerPane.getChildren().addAll(background, vbox);

        root.setCenter(centerPane);

        // Scène
        Scene scene = new Scene(root, 800, 600);
        scene.getStylesheets().add(
                getClass().getResource("/application/Application.css").toExternalForm()
        );

        primaryStage.setScene(scene);
        primaryStage.setTitle("Accueil - Gestionnaire d'Assurances");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
