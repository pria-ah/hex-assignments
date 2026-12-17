
import java.sql.*;
import java.util.*;

public class Task2 {

    public static void main(String[] args) {

        List<LearnerProgress> learners = new ArrayList<>();

        try (Connection con = ConnectionFactory.getConnection()) {

            // Read records from the view
            String selectSQL = "SELECT * FROM vw_learner_progress";

            try (PreparedStatement ps = con.prepareStatement(selectSQL);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    learners.add(new LearnerProgress(
                        rs.getInt("learner_id"),
                        rs.getString("learner_name"),
                        rs.getInt("progress")
                    ));
                }
            }

            System.out.println("Records read: " + learners.size());

            // Individual updates
            long start = System.nanoTime();

            con.setAutoCommit(false);

            String updateSQL =
                "UPDATE Learner SET progress = ? WHERE learner_id = ?";

            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {

                for (LearnerProgress learner : learners) {
                    ps.setInt(1, learner.progress() + 1);
                    ps.setInt(2, learner.learnerId());
                    ps.executeUpdate();
                }

                con.commit();
            }

            long individualTime = System.nanoTime() - start;

            // Batch updates
            start = System.nanoTime();

            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(updateSQL)) {

                for (LearnerProgress learner : learners) {
                    ps.setInt(1, learner.progress() + 2);
                    ps.setInt(2, learner.learnerId());
                    ps.addBatch();
                }

                ps.executeBatch();
                con.commit();
            }

            long batchTime = System.nanoTime() - start;

            con.setAutoCommit(true);

            System.out.println("Batch updates completed: "
                    + learners.size());

            System.out.println("Individual update time: "
                    + individualTime / 1_000_000.0 + " ms");

            System.out.println("Batch update time: "
                    + batchTime / 1_000_000.0 + " ms");

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
