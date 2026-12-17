
public class Learner {

    private int learnerId;
    private String learnerName;
    private String email;
    private int progress;

    public Learner(int learnerId, String learnerName,
                   String email, int progress) {

        this.learnerId = learnerId;
        this.learnerName = learnerName;
        this.email = email;
        this.progress = progress;
    }

    public int getLearnerId() {
        return learnerId;
    }

    public String getLearnerName() {
        return learnerName;
    }

    public String getEmail() {
        return email;
    }

    public int getProgress() {
        return progress;
    }

    public void setProgress(int progress) {
        this.progress = progress;
    }

    @Override
    public String toString() {
        return learnerId + " | " + learnerName
                + " | " + email + " | " + progress + "%";
    }
}
