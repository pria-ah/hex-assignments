
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LearnerDao {

    // CREATE
    public void create(Learner learner) throws SQLException {

        String sql = "INSERT INTO Learner VALUES (?, ?, ?, ?)";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, learner.getLearnerId());
            ps.setString(2, learner.getLearnerName());
            ps.setString(3, learner.getEmail());
            ps.setInt(4, learner.getProgress());

            ps.executeUpdate();
            System.out.println("Learner created successfully.");
        }
    }

    // READ BY ID
    public Learner findById(int id) throws SQLException {

        String sql = "SELECT * FROM Learner WHERE learner_id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Learner(
                        rs.getInt("learner_id"),
                        rs.getString("learner_name"),
                        rs.getString("email"),
                        rs.getInt("progress")
                    );
                }
            }
        }

        return null;
    }

    // UPDATE
    public void update(int id, int progress) throws SQLException {

        String sql = "UPDATE Learner SET progress = ? WHERE learner_id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, progress);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            System.out.println(
                rows > 0 ? "Learner updated successfully."
                         : "Learner not found."
            );
        }
    }

    // DELETE
    public void delete(int id) throws SQLException {

        String sql = "DELETE FROM Learner WHERE learner_id = ?";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            System.out.println(
                rows > 0 ? "Learner deleted successfully."
                         : "Learner not found."
            );
        }
    }

    // LIST ALL
    public List<Learner> list() throws SQLException {

        List<Learner> learners = new ArrayList<>();

        String sql = "SELECT * FROM Learner";

        try (Connection con = ConnectionFactory.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                learners.add(new Learner(
                    rs.getInt("learner_id"),
                    rs.getString("learner_name"),
                    rs.getString("email"),
                    rs.getInt("progress")
                ));
            }
        }

        return learners;
    }
}
