import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        String url = System.getenv().getOrDefault("DB_URL",
                "jdbc:mysql://localhost:3306/healthcare_db");
        String user = System.getenv().getOrDefault("DB_USER", "healthcare_user");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "healthcare_pass");

        try (Connection connection = DriverManager.getConnection(url, user, password);
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("SELECT 1")) {
            if (result.next()) {
                System.out.println("Java application started.");
                System.out.println("MySQL connection successful.");
                System.out.println("Database health check: " + result.getInt(1));
            }
        } catch (Exception e) {
            System.err.println("Database connection failed: " + e.getMessage());
            System.exit(1);
        }
    }
}
