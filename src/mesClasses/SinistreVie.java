package mesClasses;

import java.time.LocalDate;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import mesClassesAbsract.Sinistre;

public class SinistreVie extends Sinistre {

    private StringProperty typeEvenement;
    private DoubleProperty tauxInvalidite;
    private AssuranceVie assuranceVie;

    public SinistreVie() {
        super();
    }

    public SinistreVie(int idSinistre,
                       LocalDate dateSinistre,
                       String description,
                       double montantDommage,
                       String statut,
                       String typeEvenement,
                       double tauxInvalidite,
                       AssuranceVie assuranceVie) {

        super(idSinistre, dateSinistre, description, montantDommage, statut);

        this.typeEvenement = new SimpleStringProperty(typeEvenement);
        this.tauxInvalidite = new SimpleDoubleProperty(tauxInvalidite);
        this.assuranceVie = assuranceVie;
    }
    
    public String getTypeEvenement() {
        return typeEvenement.get();
    }

    public StringProperty typeEvenementProperty() {
        return typeEvenement;
    }

    public double getTauxInvalidite() {
        return tauxInvalidite.get();
    }

    public DoubleProperty tauxInvaliditeProperty() {
        return tauxInvalidite;
    }

    public AssuranceVie getAssuranceVie() {
        return assuranceVie;
    }

    public String getNumeroContrat() {
        return assuranceVie != null ? assuranceVie.getNumeroContrat() : "";
    }

    @Override
    public double calculerIndemnisation() {

        if (assuranceVie == null) return 0;

        double capital = assuranceVie.getCapitalAssure();
        String evenement = typeEvenement.get().toLowerCase();

        return switch (evenement) {
            case "décès naturel", "décès accidentel" -> capital;
            case "accident de transport" -> capital * 0.7;
            case "accident domestique" -> capital * 0.6;
            case "accident de travail" -> capital * 0.8;
            case "maladie grave" -> capital * 0.5;
            default -> 0;
        };
    }

    @Override
    public String appreciation() {

        String evenement = typeEvenement.get().toLowerCase();

        return switch (evenement) {
            case "décès naturel", "décès accidentel" -> "Sinistre très grave";
            case "accident de transport", "accident de travail" -> "Sinistre grave";
            case "accident domestique" -> "Sinistre moyen";
            case "maladie grave" -> "Sinistre nécessitant une assistance médicale";
            default -> "Sinistre non évalué";
        };
    }
    @Override
    public String toString() {
        return "Sinistre #" + idSinistre.get() +
               " | " + typeEvenement.get();
    }
}
