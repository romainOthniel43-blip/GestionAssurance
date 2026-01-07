package mesAjout;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import ConnexionBase.ConnexionBDD;
import mesClasses.AssuranceVie;

public class AjoutSinistreVie {

    public void ajouterSinistreVie(int idSinistre, LocalDate dateSinistre, String description,
                                   double montantDommage, String statut, AssuranceVie assuranceVie,
                                   String typeEvenement, double tauxInvalidite) {

        String sql = "INSERT INTO sinistreVie "
                   + "(idSinistre, dateSinistre, description, montantDommage, statut, idAssuranceVie, typeEvenement, tauxInvalidite) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionBDD.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idSinistre);
            pst.setDate(2, java.sql.Date.valueOf(dateSinistre));
            pst.setString(3, description);
            pst.setDouble(4, montantDommage);
            pst.setString(5, statut);

            if (assuranceVie != null) {
                pst.setInt(6, assuranceVie.getIdAssurance());
            } else {
                pst.setNull(6, java.sql.Types.INTEGER);
            }

            pst.setString(7, typeEvenement);
            pst.setDouble(8, tauxInvalidite);

            pst.executeUpdate();
            System.out.println("Sinistre Vie ajouté avec succès.");

        } catch (SQLException ex) {
            ex.printStackTrace();
            System.out.println("Erreur lors de l'insertion : " + ex.getMessage());
        }
    }
}
