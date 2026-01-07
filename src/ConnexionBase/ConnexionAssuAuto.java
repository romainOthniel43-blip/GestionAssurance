package ConnexionBase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mesClasses.AssuranceAuto;
import mesClasses.Client;
import mesClasses.Vehicule;

public class ConnexionAssuAuto {

    public static ObservableList<AssuranceAuto> getAssuranceAutoFromDb() {

        ObservableList<AssuranceAuto> assurances = FXCollections.observableArrayList();

        String sql = """
            SELECT aa.idAssurance, aa.numeroContrat, aa.dateDebut, aa.dateFin,
                   aa.primeBase, aa.statut, aa.typeCouverture, aa.bonusMalus,
                   c.idClient, c.nomClient, c.prenomClient,
                   v.idVehicule, v.marque, v.modele, v.annee
            FROM assuranceAuto aa
            JOIN client c ON aa.idClient = c.idClient
            JOIN vehicule v ON aa.idVehicule = v.idVehicule
        """;

        try (Connection con = ConnexionBDD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Client client = new Client();
                client.idClientProperty().set(rs.getInt("idClient"));
                client.nomClientProperty().set(rs.getString("nomClient"));
                client.prenomClientProperty().set(rs.getString("prenomClient"));

                Vehicule vehicule = new Vehicule();
                vehicule.idVehiculeProperty().set(rs.getInt("idVehicule"));
                vehicule.marqueProperty().set(rs.getString("marque"));
                vehicule.modeleProperty().set(rs.getString("modele"));

                int annee = rs.getInt("annee");
                if (annee > 0) {
                    vehicule.anneeProperty().set(LocalDate.of(annee, 1, 1));
                }

                AssuranceAuto assurance = new AssuranceAuto(
                        rs.getInt("idAssurance"),
                        rs.getString("numeroContrat"),
                        rs.getDate("dateDebut").toLocalDate(),
                        rs.getDate("dateFin").toLocalDate(),
                        rs.getDouble("primeBase"),
                        rs.getString("statut"),
                        client,
                        rs.getString("typeCouverture"),
                        rs.getDouble("bonusMalus"),
                        vehicule
                );

                assurances.add(assurance);
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur chargement assurances auto", e);
        }

        return assurances;
    }

    public static ObservableList<AssuranceAuto> getAssuranceByVehicule(int idVehicule) {

        ObservableList<AssuranceAuto> assurances = FXCollections.observableArrayList();

        String sql = """
            SELECT aa.idAssurance, aa.numeroContrat, aa.dateDebut, aa.dateFin,
                   aa.primeBase, aa.statut, aa.typeCouverture, aa.bonusMalus,
                   c.idClient, c.nomClient, c.prenomClient
            FROM assuranceAuto aa
            JOIN client c ON aa.idClient = c.idClient
            WHERE aa.idVehicule = ?
        """;

        try (Connection con = ConnexionBDD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, idVehicule);

            try (ResultSet rs = pst.executeQuery()) {

                while (rs.next()) {
                    Client client = new Client();
                    client.idClientProperty().set(rs.getInt("idClient"));
                    client.nomClientProperty().set(rs.getString("nomClient"));
                    client.prenomClientProperty().set(rs.getString("prenomClient"));

                    AssuranceAuto assurance = new AssuranceAuto(
                            rs.getInt("idAssurance"),
                            rs.getString("numeroContrat"),
                            rs.getDate("dateDebut").toLocalDate(),
                            rs.getDate("dateFin").toLocalDate(),
                            rs.getDouble("primeBase"),
                            rs.getString("statut"),
                            client,
                            rs.getString("typeCouverture"),
                            rs.getDouble("bonusMalus"),
                            null // Véhicule déjà connu via l'ID
                    );

                    assurances.add(assurance);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur chargement assurance par véhicule", e);
        }

        return assurances;
    }

}
