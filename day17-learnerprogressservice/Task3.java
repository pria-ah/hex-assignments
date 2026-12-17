
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Task3 {

    public static void main(String[] args) {

        ExecutorService executor = Executors.newFixedThreadPool(5);

        List<Future<LearnerProgress>> results = new ArrayList<>();

        try {

            for (int id = 101; id <= 150; id++) {

                final int learnerId = id;

                Callable<LearnerProgress> task = () -> {

                    String sql =
                        "SELECT learner_id, learner_name, progress "
                        + "FROM vw_learner_progress WHERE learner_id = ?";

                    try (Connection con =
                                ConnectionFactory.getConnection();
                         PreparedStatement ps =
                                con.prepareStatement(sql)) {

                        ps.setInt(1, learnerId);

                        try (ResultSet rs = ps.executeQuery()) {

                            if (rs.next()) {
                                return new LearnerProgress(
                                    rs.getInt("learner_id"),
                                    rs.getString("learner_name"),
                                    rs.getInt("progress")
                                );
                            }
                        }
                    }

                    return null;
                };

                Future<LearnerProgress> future =
                    executor.submit(task);

                results.add(future);
            }

            System.out.println("Loading learner progress...\n");

            int count = 0;

            for (Future<LearnerProgress> future : results) {

                LearnerProgress learner = future.get();

                if (learner != null) {
                    System.out.println(learner);
                    count++;
                }
            }

            System.out.println("\nTotal learners loaded: " + count);

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());

        } finally {

            executor.shutdown();
        }
    }
}
