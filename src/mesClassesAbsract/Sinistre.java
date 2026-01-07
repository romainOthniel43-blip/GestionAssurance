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


public abstract class Sinistre {
	protected IntegerProperty idSinistre;
	protected ObjectProperty<LocalDate> dateSinistre;
	protected StringProperty description;
	protected DoubleProperty montantDommage;
	protected StringProperty statut;
	
	public Sinistre() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Sinistre(int idSinistre, LocalDate dateSinistre, String description,
			double montantDommage, String statut) {
		super();
		this.idSinistre = new SimpleIntegerProperty (idSinistre);
		this.dateSinistre = new SimpleObjectProperty<LocalDate> (dateSinistre);
		this.description = new SimpleStringProperty (description);
		this.montantDommage = new SimpleDoubleProperty (montantDommage);
		this.statut = new SimpleStringProperty (statut);
	}
	
	public IntegerProperty getIdSinistre() {
		return idSinistre;
	}

	public void setIdSinistre(IntegerProperty idSinistre) {
		this.idSinistre = idSinistre;
	}

	public ObjectProperty<LocalDate> getDateSinistre() {
		return dateSinistre;
	}

	public void setDateSinistre(ObjectProperty<LocalDate> dateSinistre) {
		this.dateSinistre = dateSinistre;
	}

	public StringProperty getDescription() {
		return description;
	}

	public void setDescription(StringProperty description) {
		this.description = description;
	}

	public DoubleProperty getMontantDommage() {
		return montantDommage;
	}

	public void setMontantDommage(DoubleProperty montantDommage) {
		this.montantDommage = montantDommage;
	}

	public StringProperty getStatut() {
		return statut;
	}

	public void setStatut(StringProperty statut) {
		this.statut = statut;
	}


	public abstract double calculerIndemnisation();
	
	public abstract String appreciation();
	
}
