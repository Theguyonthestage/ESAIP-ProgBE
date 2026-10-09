package org.sebsy.compta.infra;

import org.sebsy.compta.domaine.Adresse;
import org.sebsy.compta.domaine.Fournisseur;

import java.sql.Connection;
import java.sql.SQLException;

public class App {
    static void main() {
        try (Connection cnx = DatabasePersistenceManager.getDataSource().getConnection()) {
            System.out.println(cnx);
            System.out.println("=======");
            System.out.println(cnx.getClass().getName());
            System.out.println("======");
            System.out.println(cnx.getMetaData().getDatabaseProductVersion());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Adresse adresse = new Adresse("7 rue de bamako", "49000", "Angers");
        System.out.println(adresse.toString());
        Adresse nantes = Adresse.ville("Nantes");
        Adresse different = Adresse.fabrique("25 rue de faim", "4400");
//        Fournisseur fournisseur = new Fournisseur();

    }

    public void showConnection() {
        System.out.println();
    }
}
