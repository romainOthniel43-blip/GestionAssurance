package mesClasses;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Client {

    private IntegerProperty idClient;
    private StringProperty nomClient;
    private StringProperty prenomClient;
    private StringProperty genre;
    private StringProperty adresse;
    private StringProperty telephone;

    public Client() {
        this.idClient = new SimpleIntegerProperty(0);
        this.nomClient = new SimpleStringProperty("Inconnu");
        this.prenomClient = new SimpleStringProperty("");
        this.genre = new SimpleStringProperty("");
        this.adresse = new SimpleStringProperty("");
        this.telephone = new SimpleStringProperty("");
    }

    public Client(int idClient, String nomClient, String prenomClient,
                  String genre, String adresse, String telephone) {

        this.idClient = new SimpleIntegerProperty(idClient);
        this.nomClient = new SimpleStringProperty(nomClient);
        this.prenomClient = new SimpleStringProperty(prenomClient);
        this.genre = new SimpleStringProperty(genre);
        this.adresse = new SimpleStringProperty(adresse);
        this.telephone = new SimpleStringProperty(telephone);
    }

    public IntegerProperty idClientProperty() {
        return idClient;
    }

    public StringProperty nomClientProperty() {
        return nomClient;
    }

    public StringProperty prenomClientProperty() {
        return prenomClient;
    }

    public StringProperty genreProperty() {
        return genre;
    }

    public StringProperty adresseProperty() {
        return adresse;
    }

    public StringProperty telephoneProperty() {
        return telephone;
    }

    public int getIdClient() {
        return idClient.get();
    }

    public String getNomClient() {
        return nomClient.get();
    }

    public String getPrenomClient() {
        return prenomClient.get();
    }

    public String getGenre() {
        return genre.get();
    }

    public String getAdresse() {
        return adresse.get();
    }

    public String getTelephone() {
        return telephone.get();
    }

    public void setIdClient(int idClient) {
        this.idClient.set(idClient);
    }

    public void setNomClient(String nomClient) {
        this.nomClient.set(nomClient);
    }

    public void setPrenomClient(String prenomClient) {
        this.prenomClient.set(prenomClient);
    }

    public void setGenre(String genre) {
        this.genre.set(genre);
    }

    public void setAdresse(String adresse) {
        this.adresse.set(adresse);
    }

    public void setTelephone(String telephone) {
        this.telephone.set(telephone);
    }
    
    @Override
    public String toString() {
        return nomClient.get();
    }
}
