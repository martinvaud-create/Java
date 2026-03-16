package BDD;

import java.sql.*;

public class db {

    private static final String URL = "jdbc:mysql://localhost:3306/Donjon & Dragon";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // vide car xammp

    public static Connection getConnexion() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connexion réussie !");
        } catch (SQLException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }
        return conn;
    }

    public static void main(String[] args) {
        getConnexion();
    }

    public String getHeroes() throws SQLException {



        Statement stmt;
        ResultSet rs;

        stmt = getConnexion().createStatement();
        rs= stmt.executeQuery("SELECT * FROM `Personnages`");

        return (rs.next())?rs.getString("Heroes"):null;






    }








}