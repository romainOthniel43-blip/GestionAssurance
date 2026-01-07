package ConnexionBase;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import mesClasses.Client;

public class ClientConnexion {

    public static ObservableList<Client> getClientsFromDb() {

        ObservableList<Client> clients = FXCollections.observableArrayList();

        String sql = "SELECT * FROM client ORDER BY nomClient";

        try (Connection con = ConnexionBDD.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Client c = new Client(
                        rs.getInt("idClient"),
                        rs.getString("nomClient"),
                        rs.getString("prenomClient"),
                        rs.getString("genre"),
                        rs.getString("adresse"),
                        rs.getString("telephone")
                );
                clients.add(c);
            }

        } catch (Exception e) {
            throw new RuntimeException("Erreur chargement clients", e);
        }

        return clients;
    }
}
