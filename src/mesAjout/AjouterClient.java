package mesAjout;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import ConnexionBase.ConnexionBDD;

public class AjouterClient {

    public void ajouterClient(int idClient,
                              String nomClient,
                              String prenomClient,
                              String genre,
                              String adresse,
                              String telephone) {

        if (idClient <= 0) {
            throw new IllegalArgumentException("ID client invalide");
        }
        if (nomClient == null || nomClient.isBlank()) {
            throw new IllegalArgumentException("Nom client obligatoire");
        }

        String sql = """
            INSERT INTO client
            (idClient, nomClient, prenomClient, genre, adresse, telephone)
            VALUES (?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConnexionBDD.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idClient);
            pst.setString(2, nomClient);
            pst.setString(3, prenomClient);
            pst.setString(4, genre);
            pst.setString(5, adresse);
            pst.setString(6, telephone);

            pst.executeUpdate();
            System.out.println("✔ Client ajouté avec succès");

        } catch (SQLException ex) {
            throw new RuntimeException("Erreur lors de l’ajout du client", ex);
        }
    }
}
