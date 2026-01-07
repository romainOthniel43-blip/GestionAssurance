package mesAjout;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

import ConnexionBase.ConnexionBDD;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mesClasses.Client;
import mesClasses.Vehicule;

public class AjoutVehicule {

    /* =========================
       AJOUT D'UN VEHICULE
       ========================= */
    public void ajouterVehicule(int idVehicule,
                                String immatriculation,
                                String marque,
                                String modele,
                                String typeMoteur,
                                LocalDate annee,
                                double prixAchat,
                                Client proprietaire) {

        if (idVehicule <= 0) {
            throw new IllegalArgumentException("ID véhicule invalide");
        }
        if (proprietaire == null || proprietaire.getIdClient() <= 0) {
            throw new IllegalArgumentException("Propriétaire invalide");
        }

        String sql = """
            INSERT INTO vehicule
            (idVehicule, immatriculation, marque, modele,
             typeMoteur, annee, prixAchat, idProprietaire)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """;

        try (Connection conn = ConnexionBDD.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idVehicule);
            pst.setString(2, immatriculation);
            pst.setString(3, marque);
            pst.setString(4, modele);
            pst.setString(5, typeMoteur);
            pst.setInt(6, annee.getYear()); // colonne YEAR
            pst.setDouble(7, prixAchat);
            pst.setInt(8, proprietaire.getIdClient());

            pst.executeUpdate();
            System.out.println("✔ Véhicule ajouté avec succès");

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de l’ajout du véhicule", e);
        }
    }

    /* =========================================
       RECUPERER TOUS LES VEHICULES D'UN CLIENT
       ========================================= */
    public ObservableList<Vehicule> getVehiculesByClient(int idClient) {

        ObservableList<Vehicule> vehicules = FXCollections.observableArrayList();

        String sql = """
            SELECT idVehicule, immatriculation, marque, modele,
                   typeMoteur, annee, prixAchat
            FROM vehicule
            WHERE idProprietaire = ?
        """;

        try (Connection conn = ConnexionBDD.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, idClient);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                Vehicule v = new Vehicule();

                v.idVehiculeProperty().set(rs.getInt("idVehicule"));
                v.immatriculationProperty().set(rs.getString("immatriculation"));
                v.marqueProperty().set(rs.getString("marque"));
                v.modeleProperty().set(rs.getString("modele"));
                v.typeMoteurProperty().set(rs.getString("typeMoteur"));
                v.prixAchatProperty().set(rs.getDouble("prixAchat"));

                int year = rs.getInt("annee");
                v.anneeProperty().set(LocalDate.of(year, 1, 1));

                vehicules.add(v);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur lors du chargement des véhicules", e);
        }

        return vehicules;
    }
}
