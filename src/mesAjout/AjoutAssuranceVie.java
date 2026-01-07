package mesAjout;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import ConnexionBase.ConnexionBDD;
import mesClasses.Client;

public class AjoutAssuranceVie {

    public void ajouterAssuranceVie(int idAssurance, String numeroContrat, LocalDate dateDebut,
            LocalDate dateFin, double primeBase, String statut, Client client, double capitalAssure,
            int dureeContrat, int ageAssure, String beneficiaire, double tauxInteret) {

        String sql = """
                INSERT INTO assurancevie( idAssurance, numeroContrat, dateDebut,
                    dateFin, primeBase, statut, idClient, capitalAssure, dureeContrat,
                    ageAssure, beneficiaire, tauxInteret) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?) """;

        try (Connection conn = ConnexionBDD.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idAssurance);
            pst.setString(2, numeroContrat);
            pst.setDate(3, java.sql.Date.valueOf(dateDebut));
            pst.setDate(4, java.sql.Date.valueOf(dateFin));
            pst.setDouble(5, primeBase);
            pst.setString(6, statut);
            pst.setInt(7, client.getIdClient());
            pst.setDouble(8, capitalAssure);
            pst.setInt(9, dureeContrat);
            pst.setInt(10, ageAssure);
            pst.setString(11, beneficiaire);
            pst.setDouble(12, tauxInteret);

            pst.executeUpdate();
            System.out.println("✔ Assurance Vie ajoutée avec succès");

        } catch (SQLException ex) {
            ex.printStackTrace();
            System.err.println("❌ Erreur lors de l'insertion : " + ex.getMessage());
        }
    }
}
