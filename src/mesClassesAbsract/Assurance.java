package mesClassesAbsract;

import java.time.LocalDate;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import mesClasses.Client;

public abstract class Assurance {

    protected IntegerProperty idAssurance;
    protected StringProperty numeroContrat;
    protected ObjectProperty<LocalDate> dateDebut;
    protected ObjectProperty<LocalDate> dateFin;
    protected DoubleProperty primeBase;
    protected StringProperty statut;
    protected Client client;

    public Assurance() {
       
    }

    public Assurance(int idAssurance, String numeroContrat, LocalDate dateDebut,
                     LocalDate dateFin, double primeBase, String statut, Client client) {

        this.idAssurance = new SimpleIntegerProperty(idAssurance);
        this.numeroContrat = new SimpleStringProperty(numeroContrat);
        this.dateDebut = new SimpleObjectProperty<>(dateDebut);
        this.dateFin = new SimpleObjectProperty<>(dateFin);
        this.primeBase = new SimpleDoubleProperty(primeBase);
        this.statut = new SimpleStringProperty(statut);
        this.client = client;
    }

    public IntegerProperty idAssuranceProperty() {
        return idAssurance;
    }

    public StringProperty numeroContratProperty() {
        return numeroContrat;
    }

    public ObjectProperty<LocalDate> dateDebutProperty() {
        return dateDebut;
    }

    public ObjectProperty<LocalDate> dateFinProperty() {
        return dateFin;
    }

    public DoubleProperty primeBaseProperty() {
        return primeBase;
    }

    public StringProperty statutProperty() {
        return statut;
    }

    public int getIdAssurance() {
        return idAssurance.get();
    }

    public String getNumeroContrat() {
        return numeroContrat.get();
    }

    public LocalDate getDateDebut() {
        return dateDebut.get();
    }

    public LocalDate getDateFin() {
        return dateFin.get();
    }

    public double getPrimeBase() {
        return primeBase.get();
    }

    public String getStatut() {
        return statut.get();
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
    

    public void setIdAssurance(IntegerProperty idAssurance) {
		this.idAssurance = idAssurance;
	}

	public void setNumeroContrat(StringProperty numeroContrat) {
		this.numeroContrat = numeroContrat;
	}

	public void setDateDebut(ObjectProperty<LocalDate> dateDebut) {
		this.dateDebut = dateDebut;
	}

	public void setDateFin(ObjectProperty<LocalDate> dateFin) {
		this.dateFin = dateFin;
	}

	public void setPrimeBase(DoubleProperty primeBase) {
		this.primeBase = primeBase;
	}

	public void setStatut(StringProperty statut) {
		this.statut = statut;
	}

    public abstract double calculerPrime();
    public abstract String appreciation();
}
