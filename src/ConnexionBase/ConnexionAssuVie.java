package ConnexionBase;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mesClasses.AssuranceVie;
import mesClasses.Client;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;

public class ConnexionAssuVie {

    public static ObservableList<AssuranceVie> getAssuranceVieFromDb() {

        ObservableList<AssuranceVie> list = FXCollections.observableArrayList();

        String sql = "SELECT av.*, c.idClient, c.nomClient " +
                     "FROM assurancevie av " +
                     "JOIN client c ON av.idClient = c.idClient";

        try (Connection con = ConnexionBDD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                LocalDate dateDebut = rs.getDate("dateDebut") != null
                        ? rs.getDate("dateDebut").toLocalDate()
                        : null;

                LocalDate dateFin = rs.getDate("dateFin") != null
                        ? rs.getDate("dateFin").toLocalDate()
                        : null;

                Client client = new Client();
                client.setIdClient(rs.getInt("idClient"));
                client.setNomClient(rs.getString("nomClient"));

                AssuranceVie assuranceVie = new AssuranceVie(
                        rs.getInt("idAssurance"),
                        rs.getString("numeroContrat"),
                        dateDebut,
                        dateFin,
                        rs.getDouble("primeBase"),
                        rs.getString("statut"),
                        client, 
                        rs.getDouble("capitalAssure"),
                        rs.getInt("dureeContrat"),
                        rs.getInt("ageAssure"),
                        rs.getString("beneficiaire"),
                        rs.getDouble("tauxInteret")
                );

                list.add(assuranceVie);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur lors du chargement des assurances vie : " + e.getMessage());
        }

        return list;
    }

    public static ObservableList<AssuranceVie> getAssuranceByClient(int idClientRecherche) {

        ObservableList<AssuranceVie> list = FXCollections.observableArrayList();

        String sql = "SELECT av.*, c.idClient, c.nomClient " +
                     "FROM assurancevie av " +
                     "JOIN client c ON av.idClient = c.idClient " +
                     "WHERE c.idClient = " + idClientRecherche;

        try (Connection con = ConnexionBDD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                LocalDate dateDebut = rs.getDate("dateDebut") != null
                        ? rs.getDate("dateDebut").toLocalDate()
                        : null;

                LocalDate dateFin = rs.getDate("dateFin") != null
                        ? rs.getDate("dateFin").toLocalDate()
                        : null;

                Client client = new Client();
                client.setIdClient(rs.getInt("idClient"));
                client.setNomClient(rs.getString("nomClient"));

                AssuranceVie assuranceVie = new AssuranceVie(
                        rs.getInt("idAssurance"),
                        rs.getString("numeroContrat"),
                        dateDebut,
                        dateFin,
                        rs.getDouble("primeBase"),
                        rs.getString("statut"),
                        client,
                        rs.getDouble("capitalAssure"),
                        rs.getInt("dureeContrat"),
                        rs.getInt("ageAssure"),
                        rs.getString("beneficiaire"),
                        rs.getDouble("tauxInteret")
                );

                list.add(assuranceVie);
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Erreur lors du chargement des assurances du client : " + e.getMessage());
        }

        return list;
    }
}
