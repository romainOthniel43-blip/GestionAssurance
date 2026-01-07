package mesClasses;

import java.time.LocalDate;

import javafx.beans.property.*;

public class Vehicule {

    private IntegerProperty idVehicule;
    private StringProperty immatriculation;
    private StringProperty marque;
    private StringProperty modele;
    private StringProperty typeMoteur;
    private ObjectProperty<LocalDate> annee;
    private DoubleProperty prixAchat;
    private Client proprietaire;

    public Vehicule() {
        this.idVehicule = new SimpleIntegerProperty(0);
        this.immatriculation = new SimpleStringProperty("");
        this.marque = new SimpleStringProperty("");
        this.modele = new SimpleStringProperty("");
        this.typeMoteur = new SimpleStringProperty("");
        this.annee = new SimpleObjectProperty<>(LocalDate.now());
        this.prixAchat = new SimpleDoubleProperty(0.0);
        this.proprietaire = null;
    }

    public Vehicule(int idVehicule, String immatriculation, String marque,
                    String modele, String typeMoteur, LocalDate annee,
                    double prixAchat, Client proprietaire) {

        this.idVehicule = new SimpleIntegerProperty(idVehicule);
        this.immatriculation = new SimpleStringProperty(immatriculation);
        this.marque = new SimpleStringProperty(marque);
        this.modele = new SimpleStringProperty(modele);
        this.typeMoteur = new SimpleStringProperty(typeMoteur);
        this.annee = new SimpleObjectProperty<>(annee);
        this.prixAchat = new SimpleDoubleProperty(prixAchat);
        this.proprietaire = proprietaire;
    }

    public IntegerProperty idVehiculeProperty() {
        return idVehicule;
    }

    public StringProperty immatriculationProperty() {
        return immatriculation;
    }

    public StringProperty marqueProperty() {
        return marque;
    }

    public StringProperty modeleProperty() {
        return modele;
    }

    public StringProperty typeMoteurProperty() {
        return typeMoteur;
    }

    public ObjectProperty<LocalDate> anneeProperty() {
        return annee;
    }

    public DoubleProperty prixAchatProperty() {
        return prixAchat;
    }

    public int getIdVehicule() {
        return idVehicule.get();
    }

    public String getImmatriculation() {
        return immatriculation.get();
    }

    public String getMarque() {
        return marque.get();
    }

    public String getModele() {
        return modele.get();
    }

    public String getTypeMoteur() {
        return typeMoteur.get();
    }

    public LocalDate getAnnee() {
        return annee.get();
    }

    public double getPrixAchat() {
        return prixAchat.get();
    }

    public Client getProprietaire() {
        return proprietaire;
    }

    public void setProprietaire(Client proprietaire) {
        this.proprietaire = proprietaire;
    }

    @Override
    public String toString() {
        return marque.get() + " - " + modele.get();
    }
}
