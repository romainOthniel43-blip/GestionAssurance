package ConnexionBase;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mesClasses.AssuranceVie;
import mesClasses.SinistreVie;

public class ConnexionSiniVie {

    /* =====================================
       MÉTHODE EXISTANTE (INTOUCHABLE)
       Utilisée pour affichage général
       ===================================== */
    public static ObservableList<SinistreVie> getSinistreVieFromDb() {

        ObservableList<SinistreVie> list = FXCollections.observableArrayList();

        String sql = """
            SELECT 
                s.idSinistre,
                s.dateSinistre,
                s.description,
                s.montantDommage,
                s.statut,
                s.typeEvenement,
                s.tauxInvalidite,
                s.idAssuranceVie,
                a.numeroContrat
            FROM sinistreVie s
            LEFT JOIN assuranceVie a ON s.idAssuranceVie = a.idAssurance
        """;

        try (Connection con = ConnexionBDD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                AssuranceVie assurance = null;
                int idAssuranceVie = rs.getInt("idAssuranceVie");

                if (!rs.wasNull()) {
                    assurance = new AssuranceVie();
                    assurance.setIdAssurance(
                            new SimpleIntegerProperty(idAssuranceVie)
                    );
                    assurance.setNumeroContrat(
                            new SimpleStringProperty(rs.getString("numeroContrat"))
                    );
                }

                SinistreVie sinistre = new SinistreVie(
                        rs.getInt("idSinistre"),
                        rs.getDate("dateSinistre").toLocalDate(),
                        rs.getString("description"),
                        rs.getDouble("montantDommage"),
                        rs.getString("statut"),
                        rs.getString("typeEvenement"),
                        rs.getDouble("tauxInvalidite"),
                        assurance
                );

                list.add(sinistre);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur lors du chargement des sinistres Vie",
                    e
            );
        }

        return list;
    }

    /* =====================================
       NOUVELLE MÉTHODE – PAR CLIENT
       Utilisée pour INDEMNISATION
       ===================================== */
    public static ObservableList<SinistreVie> getSinistreVieByClient(int idClient) {

        ObservableList<SinistreVie> list = FXCollections.observableArrayList();

        String sql = """
            SELECT 
                s.idSinistre,
                s.dateSinistre,
                s.description,
                s.montantDommage,
                s.statut,
                s.typeEvenement,
                s.tauxInvalidite,
                a.idAssurance,
                a.numeroContrat,
                a.capitalAssure,
                a.tauxInteret
            FROM sinistreVie s
            JOIN assuranceVie a ON s.idAssuranceVie = a.idAssurance
            WHERE a.idClient = ?
        """;

        try (Connection con = ConnexionBDD.getConnection();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setInt(1, idClient);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {

                // ✅ Assurance COMPLETTE (calcul OK)
                AssuranceVie assurance = new AssuranceVie();
                assurance.setIdAssurance(
                        new SimpleIntegerProperty(rs.getInt("idAssurance"))
                );
                assurance.setNumeroContrat(
                        new SimpleStringProperty(rs.getString("numeroContrat"))
                );
                assurance.capitalAssureProperty().set(
                        rs.getDouble("capitalAssure")
                );
                assurance.tauxInteretProperty().set(
                        rs.getDouble("tauxInteret")
                );

                // Sinistre
                SinistreVie sinistre = new SinistreVie(
                        rs.getInt("idSinistre"),
                        rs.getDate("dateSinistre").toLocalDate(),
                        rs.getString("description"),
                        rs.getDouble("montantDommage"),
                        rs.getString("statut"),
                        rs.getString("typeEvenement"),
                        rs.getDouble("tauxInvalidite"),
                        assurance
                );

                list.add(sinistre);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur lors du chargement des sinistres Vie du client",
                    e
            );
        }

        return list;
    }
}
