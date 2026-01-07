package ConnexionBase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mesClasses.Client;
import mesClasses.Vehicule;

public class ConnexionVehicule {

    public static ObservableList<Vehicule> getVehiculesFromDb() {

        ObservableList<Vehicule> vehicules = FXCollections.observableArrayList();

        String sql = """
            SELECT v.idVehicule, v.immatriculation, v.marque, v.modele,
                   v.typeMoteur, v.annee, v.prixAchat,
                   c.idClient, c.nomClient, c.prenomClient
            FROM vehicule v
            JOIN client c ON v.idProprietaire = c.idClient
        """;

        try (Connection con = ConnexionBDD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {

                Client proprietaire = new Client();
                proprietaire.idClientProperty().set(rs.getInt("idClient"));
                proprietaire.nomClientProperty().set(rs.getString("nomClient"));
                proprietaire.prenomClientProperty().set(rs.getString("prenomClient"));

                Vehicule v = new Vehicule();
                v.idVehiculeProperty().set(rs.getInt("idVehicule"));
                v.immatriculationProperty().set(rs.getString("immatriculation"));
                v.marqueProperty().set(rs.getString("marque"));
                v.modeleProperty().set(rs.getString("modele"));
                v.typeMoteurProperty().set(rs.getString("typeMoteur"));
                v.prixAchatProperty().set(rs.getDouble("prixAchat"));

                int annee = rs.getInt("annee");
                v.anneeProperty().set(LocalDate.of(annee, 1, 1));

                v.setProprietaire(proprietaire);

                vehicules.add(v);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur chargement véhicules", e);
        }

        return vehicules;
    }

    public static ObservableList<Vehicule> getVehiculesByClient(int idClient) {

        ObservableList<Vehicule> vehicules = FXCollections.observableArrayList();

        String sql = """
            SELECT v.idVehicule, v.immatriculation, v.marque, v.modele,
                   v.typeMoteur, v.annee, v.prixAchat
            FROM vehicule v
            WHERE v.idProprietaire = ?
        """;

        try (Connection con = ConnexionBDD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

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

                int annee = rs.getInt("annee");
                v.anneeProperty().set(LocalDate.of(annee, 1, 1));

                vehicules.add(v);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur chargement véhicules par client", e);
        }

        return vehicules;
    }
}
