package mesClasses;

import java.time.LocalDate;

import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import mesClassesAbsract.Sinistre;

public class SinistreAuto extends Sinistre {

    private StringProperty typeAccident = new SimpleStringProperty();
    private DoubleProperty degatsMateriels = new SimpleDoubleProperty();
    private BooleanProperty responsable = new SimpleBooleanProperty();
    private AssuranceAuto assuranceAuto;

    public SinistreAuto() {
        super();
    }

    public SinistreAuto(
            int idSinistre,
            LocalDate dateSinistre,
            String description,
            double montantDommage,
            String statut,
            String typeAccident,
            double degatsMateriels,
            Boolean responsable,
            AssuranceAuto assuranceAuto
    ) {
        super(idSinistre, dateSinistre, description, montantDommage, statut);

        this.typeAccident.set(typeAccident);
        this.degatsMateriels.set(degatsMateriels);
        this.responsable.set(responsable);
        this.assuranceAuto = assuranceAuto;
    }

    public String getTypeAccident() {
        return typeAccident.get();
    }

    public StringProperty typeAccidentProperty() {
        return typeAccident;
    }

    public double getDegatsMateriels() {
        return degatsMateriels.get();
    }

    public DoubleProperty degatsMaterielsProperty() {
        return degatsMateriels;
    }

    public boolean isResponsable() {
        return responsable.get();
    }

    public BooleanProperty responsableProperty() {
        return responsable;
    }

    public AssuranceAuto getAssuranceAuto() {
        return assuranceAuto;
    }

    public void setAssuranceAuto(AssuranceAuto assuranceAuto) {
        this.assuranceAuto = assuranceAuto;
    }

    public String getNumeroContrat() {
        return assuranceAuto != null
                ? assuranceAuto.getNumeroContrat()
                : "";
    }

    @Override
    public double calculerIndemnisation() {

        if (assuranceAuto == null || assuranceAuto.getVehicule() == null) {
            return 0;
        }

        double degats = degatsMateriels.get();
        double prixVehicule = assuranceAuto.getVehicule().getPrixAchat();

        String accident = typeAccident.get().toLowerCase();
        String couverture = assuranceAuto.getTypeCouverture().toLowerCase();

        if (couverture.equals("tiers")) {

            if (accident.equals("vol ou tentative") || accident.equals("vandalisme")) {
                return 0;
            } else if (responsable.get()) {
                return 0;
            }
            return Math.min(degats, prixVehicule);

        } else if (couverture.equals("tous risques")) {
            return Math.min(degats, prixVehicule);
        }

        return 0;
    }

    @Override
    public String appreciation() {

        String accident = typeAccident.get().toLowerCase();

        if (accident.equals("collision") || accident.equals("choc contre un objet")) {
            return "Sinistre de circulation";
        } else if (accident.equals("sortie de route") || accident.equals("accident avec pieton")) {
            return "Sinistre routier grave";
        } else if (accident.equals("incendie") || accident.equals("vol ou tentative")) {
            return "Sinistre très grave";
        } else if (accident.equals("vandalisme")) {
            return "Sinistre intentionnel";
        } else if (accident.equals("catastrophe naturelle")) {
            return "Sinistre exceptionnel";
        }

        return "Sinistre non évalué";
    }
    @Override
    public String toString() {
        return "Sinistre #" + idSinistre.get() +
               " | " + typeAccident.get();
    }

}
