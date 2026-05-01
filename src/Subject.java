import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Subject {

    private String name;   // Why private 👉 Other classes cannot directly change these values.(Encapsulation 🔐)
    private LocalDate examDate;
    private int difficulty;
    private int studyHours;
    private int priority;

    // Full Constructor (initialize everything properly)
    public Subject(String name, LocalDate examDate, int difficulty,
                   int studyHours, int priority) {
        this.name = name;
        this.examDate = examDate;
        this.difficulty = difficulty;
        this.studyHours = studyHours;
        this.priority = priority;
    }

    // Getters (method to access private data).
    // Since variables are private, we need a way to read them.
    // This allows other classes to safely read the value.

    public String getName() {
        return name;
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public int getStudyHours() {
        return studyHours;
    }

    public int getPriority() {
        return priority;
    }

    public long daysLeft() {
        return ChronoUnit.DAYS.between(LocalDate.now(), examDate);
    }

    // Setters (if you want to update later)
    public void setStudyHours(int studyHours) {
        this.studyHours = studyHours;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    // toString method
    @Override
    public String toString() {
        return "Subject Name: " + name +
                ", Exam Date: " + examDate +
                ", Difficulty: " + difficulty +
                ", Study Hours: " + studyHours +
                ", Priority: " + priority +
                ", Days Left: " + daysLeft();

    }
}
