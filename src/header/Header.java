package header;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;

public class Header extends HBox  {
	private Label titreLabel;
	
	public Header(String titreText) {
	Image logoImg = new Image(getClass().getResourceAsStream("/images/log.jpg"));
	ImageView log = new ImageView(logoImg);
	log.setFitHeight(100);
	log.setFitWidth(100);
	log.setPreserveRatio(true);
	
	titreLabel = new Label(titreText);
	titreLabel.getStyleClass().add("header");
	this.setAlignment(Pos.CENTER_LEFT);
	this.getStyleClass().add("header-titre");
	this.getChildren().addAll(log, titreLabel);
	HBox.setMargin(log, new Insets(10, 10, 10, 10));
	}
	public void setTitre(String nouveauTitre) {
		titreLabel.setText(nouveauTitre);
	}
}
