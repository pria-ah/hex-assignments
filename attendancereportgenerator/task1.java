
import java.util.HashMap;
import java.util.Objects;

class Learner {
    int learnerId;
    String name;

    Learner(int learnerId, String name) {
        this.learnerId = learnerId;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Learner))
            return false;

        Learner other = (Learner) obj;
        return learnerId == other.learnerId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(learnerId);
    }

    @Override
    public String toString() {
        return learnerId + " - " + name;
    }
}

class Course {
    int courseId;
    String courseName;

    Course(int courseId, String courseName) {
        this.courseId = courseId;
        this.courseName = courseName;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;

        if (!(obj instanceof Course))
            return false;

        Course other = (Course) obj;
        return courseId == other.courseId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseId);
    }

    @Override
    public String toString() {
        return courseId + " - " + courseName;
    }
}

public class task1 {
    public static void main(String[] args) {

        HashMap<Learner, Integer> learnerMap = new HashMap<>();

        Learner l1 = new Learner(101, "Asha");
        Learner l2 = new Learner(101, "Asha Kumar");
        Learner l3 = new Learner(102, "Ravi");

        learnerMap.put(l1, 90);
        learnerMap.put(l2, 95);
        learnerMap.put(l3, 85);

        System.out.println("Learner Map:");
        System.out.println(learnerMap);

        HashMap<Course, Integer> courseMap = new HashMap<>();

        Course c1 = new Course(1, "Java");
        Course c2 = new Course(1, "Java Programming");
        Course c3 = new Course(2, "Python");

        courseMap.put(c1, 80);
        courseMap.put(c2, 90);
        courseMap.put(c3, 85);

        System.out.println("\nCourse Map:");
        System.out.println(courseMap);
    }
}
