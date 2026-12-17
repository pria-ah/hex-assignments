
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLTimeoutException;
import java.sql.SQLTransientException;

public class Task4 {

    static void loadLearner(int id) {

        int maxAttempts = 3;

        for (int attempt = 1; attempt <= maxAttempts; attempt++) {

            try (Connection con = ConnectionFactory.getConnection()) {

                String sql =
                    "SELECT * FROM Learner WHERE learner_id = ?";

                try (PreparedStatement ps = con.prepareStatement(sql)) {

                    ps.setQueryTimeout(5);
                    ps.setInt(1, id);

                    try (ResultSet rs = ps.executeQuery()) {

                        if (rs.next()) {
                            System.out.println(
                                "Learner Found: "
                                + rs.getString("learner_name")
                            );
                        } else {
                            System.out.println("Learner not found.");
                        }
                    }
                }

                return;

            } catch (SQLTimeoutException e) {

                System.out.println(
                    "Query timed out. Attempt: " + attempt
                );

            } catch (SQLTransientException e) {

                System.out.println(
                    "Temporary database error. Attempt: " + attempt
                );

            } catch (SQLException e) {

                System.out.println(
                    "Database error: " + e.getMessage()
                );

                return;
            }

            if (attempt < maxAttempts) {

                try {
                    Thread.sleep(1000);

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    System.out.println("Retry interrupted.");
                    return;
                }
            }
        }

        System.out.println("Maximum retries reached.");
    }

    public static void main(String[] args) {

        DriverManager.setLoginTimeout(5);

        System.out.println("--- Database Retry Example ---");

        loadLearner(101);
    }
}
