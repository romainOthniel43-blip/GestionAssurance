package mesAjout;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import ConnexionBase.ConnexionBDD;
import mesClassesAbsract.Assurance;

public class AjoutSinistreAuto {
	public void ajouterSinistreAuto(int idSinistre, LocalDate dateSinistre, String description,
			double montantDommage, String statut, Assurance assurance,String typeAccident, double degatsMateriels, Boolean responsable) {
		String sql = """
				INSERT INTO sinistreAuto(
				    idSinistre,
				    dateSinistre,
				    description,
				    montantDommage,
				    statut,
				    idAssuranceAuto,
				    typeAccident,
				    degatsMateriels,
				    responsable
				)
				VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
				""";
		
		try (Connection conn = ConnexionBDD.getConnection();
				PreparedStatement pst = conn.prepareStatement(sql)){
					pst.setInt(1, idSinistre);
					pst.setDate(2, Date.valueOf(dateSinistre));
					pst.setString(3, description);
					pst.setDouble(4, montantDommage);
					pst.setString(5, statut);
					pst.setInt(6, assurance.getIdAssurance());
					pst.setString(7, typeAccident);
					pst.setDouble(8, degatsMateriels);
					pst.setBoolean(9, responsable);

					pst.executeUpdate();
					System.out.print("Ajouter avec succès");
				}
		catch(SQLException ex){
			ex.printStackTrace();
			System.out.print("Erreur lors de l'incertion "+ ex.getMessage());
		}
	}
}
