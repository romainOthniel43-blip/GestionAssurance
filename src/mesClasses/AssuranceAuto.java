package mesClasses;

import java.time.LocalDate;

import javafx.beans.property.*;
import mesClassesAbsract.Assurance;

public class AssuranceAuto extends Assurance {

    private StringProperty typeCouverture;
    private DoubleProperty bonusMalus;
    private Vehicule vehicule;

    public AssuranceAuto() {
        super();
        this.client = new Client();
        this.typeCouverture = new SimpleStringProperty("");
        this.bonusMalus = new SimpleDoubleProperty(0);
    }

    public AssuranceAuto(int idAssurance, String numeroContrat, LocalDate dateDebut,
                         LocalDate dateFin, double primeBase, String statut,
                         Client client, String typeCouverture,
                         double bonusMalus, Vehicule vehicule) {

        super(idAssurance, numeroContrat, dateDebut, dateFin, primeBase, statut, client);
        this.typeCouverture = new SimpleStringProperty(typeCouverture);
        this.bonusMalus = new SimpleDoubleProperty(bonusMalus);
        this.vehicule = vehicule;
    }

    public StringProperty typeCouvertureProperty() { return typeCouverture; }
    public DoubleProperty bonusMalusProperty() { return bonusMalus; }

    public String getTypeCouverture() { return typeCouverture.get(); }
    public void setTypeCouverture(String type) { this.typeCouverture.set(type); }

    public double getBonusMalus() { return bonusMalus.get(); }
    public void setBonusMalus(double bonus) { this.bonusMalus.set(bonus); }

    public Vehicule getVehicule() { return vehicule; }
    public void setVehicule(Vehicule vehicule) { this.vehicule = vehicule; }

    @Override
    public double calculerPrime() {
        double prime = primeBase.get();

        if ("Tous risques".equalsIgnoreCase(getTypeCouverture())) {
            prime += 200;
        }

        if (vehicule != null && vehicule.getAnnee() != null) {
            int anneeVehicule = vehicule.getAnnee().getYear();
            int anneeActuelle = LocalDate.now().getYear();
            if (anneeActuelle - anneeVehicule <= 5) {
                prime += 150;
            }
        }

        return prime + bonusMalus.get();
    }

    @Override
    public String appreciation() {
        double prime = calculerPrime();
        if (prime < 500) return "Assurance économique";
        else if (prime < 1000) return "Assurance standard";
        else return "Assurance premium";
    }

    @Override
    public String toString() {
        return numeroContrat.get();
    }
    public StringProperty nomClientProperty() {
        return client != null ? client.nomClientProperty() : new SimpleStringProperty("Inconnu");
    }


}
