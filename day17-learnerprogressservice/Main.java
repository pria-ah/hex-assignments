
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        LearnerDao dao = new LearnerDao();

        try {

            // CREATE
            System.out.println("--- CREATE ---");

            Learner learner = new Learner(
                104, "Karthik", "karthik@gmail.com", 80
            );

            dao.create(learner);

            // READ
            System.out.println("\n--- FIND BY ID ---");

            Learner found = dao.findById(104);

            if (found != null) {
                System.out.println(found);
            } else {
                System.out.println("Learner not found.");
            }

            // UPDATE
            System.out.println("\n--- UPDATE ---");

            dao.update(104, 95);

            // LIST
            System.out.println("\n--- LIST ALL ---");

            for (Learner l : dao.list()) {
                System.out.println(l);
            }

            // DELETE
            System.out.println("\n--- DELETE ---");

            dao.delete(104);

            // VERIFY DELETE
            System.out.println("\n--- VERIFY DELETE ---");

            Learner deleted = dao.findById(104);

            System.out.println(
                deleted == null
                    ? "Learner successfully removed."
                    : deleted
            );

        } catch (SQLException e) {

            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
