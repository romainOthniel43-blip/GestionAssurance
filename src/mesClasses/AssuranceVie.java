package mesClasses;

import java.time.LocalDate;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import mesClassesAbsract.Assurance;

public class AssuranceVie extends Assurance {

    private DoubleProperty capitalAssure;
    private IntegerProperty dureeContrat;
    private IntegerProperty ageAssure;
    private StringProperty beneficiaire;
    private DoubleProperty tauxInteret;

    // Constructeur par défaut : toutes les propriétés initialisées
    public AssuranceVie() {
        super();
        this.capitalAssure = new SimpleDoubleProperty(0);
        this.dureeContrat = new SimpleIntegerProperty(0);
        this.ageAssure = new SimpleIntegerProperty(0);
        this.beneficiaire = new SimpleStringProperty("");
        this.tauxInteret = new SimpleDoubleProperty(0);
    }

    // Constructeur complet
    public AssuranceVie(int idAssurance, String numeroContrat, LocalDate dateDebut, LocalDate dateFin,
                        double primeBase, String statut, Client client,
                        double capitalAssure, int dureeContrat, int ageAssure,
                        String beneficiaire, double tauxInteret) {
        super(idAssurance, numeroContrat, dateDebut, dateFin, primeBase, statut, client);

        this.capitalAssure = new SimpleDoubleProperty(capitalAssure);
        this.dureeContrat = new SimpleIntegerProperty(dureeContrat);
        this.ageAssure = new SimpleIntegerProperty(ageAssure);
        this.beneficiaire = new SimpleStringProperty(beneficiaire);
        this.tauxInteret = new SimpleDoubleProperty(tauxInteret);
    }

    // Getters / setters standards (pour valeurs, pas Property)
    public double getCapitalAssure() {
        return capitalAssure.get();
    }

    public void setCapitalAssure(double capitalAssure) {
        this.capitalAssure.set(capitalAssure);
    }

    public int getDureeContrat() {
        return dureeContrat.get();
    }

    public void setDureeContrat(int dureeContrat) {
        this.dureeContrat.set(dureeContrat);
    }

    public int getAgeAssure() {
        return ageAssure.get();
    }

    public void setAgeAssure(int ageAssure) {
        this.ageAssure.set(ageAssure);
    }

    public String getBeneficiaire() {
        return beneficiaire.get();
    }

    public void setBeneficiaire(String beneficiaire) {
        this.beneficiaire.set(beneficiaire);
    }

    public double getTauxInteret() {
        return tauxInteret.get();
    }

    public void setTauxInteret(double tauxInteret) {
        this.tauxInteret.set(tauxInteret);
    }

    // Property getters (pour binding JavaFX)
    public DoubleProperty capitalAssureProperty() {
        return capitalAssure;
    }

    public IntegerProperty dureeContratProperty() {
        return dureeContrat;
    }

    public IntegerProperty ageAssureProperty() {
        return ageAssure;
    }

    public StringProperty beneficiaireProperty() {
        return beneficiaire;
    }

    public DoubleProperty tauxInteretProperty() {
        return tauxInteret;
    }

    public StringProperty nomClientProperty() {
        return client != null
                ? client.nomClientProperty()
                : new SimpleStringProperty("Inconnu");
    }

    @Override
    public double calculerPrime() {
        double prime = primeBase.get();
        prime += capitalAssure.get() * tauxInteret.get() / 100;
        return prime;
    }

    @Override
    public String appreciation() {
        double prime = calculerPrime();
        if (prime < 400) {
            return "Assurance Accessible";
        } else if (prime <= 800) {
            return "Assurance Équilibrée";
        } else {
            return "Assurance Élevée";
        }
    }

    @Override
    public String toString() {
        return numeroContrat.get();
    }
}
