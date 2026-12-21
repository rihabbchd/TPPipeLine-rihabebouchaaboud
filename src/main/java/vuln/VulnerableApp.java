package vuln;

import java.io.IOException;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class VulnerableApp {

    // Mauvaise pratique : mot de passe ecrit en dur
    private static final String DB_PASSWORD = "admin123";

    // Injection SQL : la requete est construite par concatenation
    public static ResultSet findUser(Connection c, String name) throws SQLException {
        Statement st = c.createStatement();
        return st.executeQuery("SELECT * FROM users WHERE name = '" + name + "'");
    }

    // Algorithme de hachage faible (MD5)
    public static byte[] hash(String s) throws Exception {
        MessageDigest md = MessageDigest.getInstance("MD5");
        return md.digest(s.getBytes());
    }

    // Injection de commande : entree utilisateur passee au systeme
    public static void run(String userInput) throws IOException {
        Runtime.getRuntime().exec("cmd /c " + userInput);
    }

    // XSS : entree utilisateur ecrite telle quelle dans du HTML
    public static String page(String name) {
        return "<html><body>Bonjour " + name + "</body></html>";
    }

    public static void main(String[] args) {
        System.out.println(page("DevOps"));
    }
}
