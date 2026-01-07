package mesAjout;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;

import ConnexionBase.ConnexionBDD;
import mesClasses.Client;
import mesClasses.Vehicule;

public class AjoutAssuranceAuto {

    public void ajouterAssuranceAuto(int idAssurance,
                                     String numeroContrat,
                                     LocalDate dateDebut,
                                     LocalDate dateFin,
                                     double primeBase,
                                     String statut,
                                     Client client,
                                     String typeCouverture,
                                     double bonusMalus,
                                     Vehicule vehicule) {

        if (client == null || client.getIdClient() <= 0) {
            throw new IllegalArgumentException("Client invalide !");
        }

        if (vehicule == null || vehicule.getIdVehicule() <= 0) {
            throw new IllegalArgumentException("Véhicule invalide !");
        }

        if (typeCouverture == null || typeCouverture.isBlank()) {
            throw new IllegalArgumentException("Type de couverture invalide !");
        }

        if (dateDebut == null || dateFin == null || dateFin.isBefore(dateDebut)) {
            throw new IllegalArgumentException("Dates invalides !");
        }

        String sql = """
            INSERT INTO assuranceAuto
            (idAssurance, numeroContrat, dateDebut, dateFin, primeBase, statut,
             idClient, typeCouverture, bonusMalus, idVehicule)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConnexionBDD.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idAssurance);
            pst.setString(2, numeroContrat);
            pst.setDate(3, java.sql.Date.valueOf(dateDebut));
            pst.setDate(4, java.sql.Date.valueOf(dateFin));
            pst.setDouble(5, primeBase);
            pst.setString(6, statut);
            pst.setInt(7, client.getIdClient());
            pst.setString(8, typeCouverture);
            pst.setDouble(9, bonusMalus);
            pst.setInt(10, vehicule.getIdVehicule());

            pst.executeUpdate();
            System.out.println("✔ Assurance auto ajoutée avec succès");

        } catch (SQLException ex) {
            throw new RuntimeException("Erreur insertion assurance auto", ex);
        }
    }
}
