package ConnexionBase;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import mesClasses.AssuranceAuto;
import mesClasses.SinistreAuto;

public class ConnexionSiniAuto {

    // ✅ MÉTHODE EXISTANTE (on ne touche pas)
    public static ObservableList<SinistreAuto> getSinistreAutoFromDb() {

        ObservableList<SinistreAuto> list = FXCollections.observableArrayList();

        String sql = """
            SELECT 
                s.idSinistre,
                s.dateSinistre,
                s.description,
                s.montantDommage,
                s.statut,
                s.typeAccident,
                s.degatsMateriels,
                s.responsable,
                s.idAssuranceAuto,
                a.numeroContrat
            FROM sinistreAuto s
            LEFT JOIN assuranceAuto a ON s.idAssuranceAuto = a.idAssurance
            """;

        try (Connection con = ConnexionBDD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                AssuranceAuto assurance = null;
                int idAssuranceAuto = rs.getInt("idAssuranceAuto");
                if (!rs.wasNull()) {
                    assurance = new AssuranceAuto();
                    assurance.setIdAssurance(new SimpleIntegerProperty(idAssuranceAuto));
                    assurance.setNumeroContrat(
                        new SimpleStringProperty(rs.getString("numeroContrat"))
                    );
                }

                SinistreAuto sinistre = new SinistreAuto(
                        rs.getInt("idSinistre"),
                        rs.getDate("dateSinistre").toLocalDate(),
                        rs.getString("description"),
                        rs.getDouble("montantDommage"),
                        rs.getString("statut"),
                        rs.getString("typeAccident"),
                        rs.getDouble("degatsMateriels"),
                        rs.getBoolean("responsable"),
                        assurance
                );

                list.add(sinistre);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Erreur lors du chargement des sinistres auto", e
            );
        }

        return list;
    }

    // ⭐ NOUVELLE MÉTHODE : SINISTRES PAR CLIENT
    public static ObservableList<SinistreAuto> getSinistreAutoByClient(int idClient) {

        ObservableList<SinistreAuto> list = FXCollections.observableArrayList();

        String sql = """
            SELECT 
                s.idSinistre,
                s.dateSinistre,
                s.description,
                s.montantDommage,
                s.statut,
                s.typeAccident,
                s.degatsMateriels,
                s.responsable,
                s.idAssuranceAuto,
                a.numeroContrat
            FROM sinistreAuto s
            JOIN assuranceAuto a ON s.idAssuranceAuto = a.idAssurance
            JOIN client c ON a.idClient = c.idClient
            WHERE c.idClient = ?
            """;

        try (Connection con = ConnexionBDD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idClient);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                AssuranceAuto assurance = new AssuranceAuto();
                assurance.setIdAssurance(
                    new SimpleIntegerProperty(rs.getInt("idAssuranceAuto"))
                );
                assurance.setNumeroContrat(
                    new SimpleStringProperty(rs.getString("numeroContrat"))
                );

                SinistreAuto sinistre = new SinistreAuto(
                        rs.getInt("idSinistre"),
                        rs.getDate("dateSinistre").toLocalDate(),
                        rs.getString("description"),
                        rs.getDouble("montantDommage"),
                        rs.getString("statut"),
                        rs.getString("typeAccident"),
                        rs.getDouble("degatsMateriels"),
                        rs.getBoolean("responsable"),
                        assurance
                );

                list.add(sinistre);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                "Erreur lors du chargement des sinistres auto par client", e
            );
        }

        return list;
    }
}
