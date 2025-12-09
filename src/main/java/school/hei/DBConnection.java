package school.hei;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private String jdbcUrl = "jdbc:postgresql://localhost:5432/product_management_db";
    private String username = "product_manager_user";
    private String password = "123456";

    public Connection getDBConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(jdbcUrl, username, password);
            System.out.println("Connexion réussie !");
        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
        }
        return connection;
    }

    public static void main(String[] args) {
        DBConnection db = new DBConnection();
        Connection conn = db.getDBConnection();
        if (conn != null) {
            System.out.println("Vous pouvez maintenant utiliser la connexion !");
        }
    }
}
