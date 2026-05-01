import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDate;


public class StudyPlanner {

    private ArrayList<Subject> subjects;

    // Constructor
    public StudyPlanner() {
        subjects = new ArrayList<>();
    }

    // Add Subject
    public void addSubject(Subject subject) {
        subjects.add(subject);
        System.out.println("Subject added successfully!");
    }

    // Display All Subjects
    public void displaySubjects() {

        if (subjects.isEmpty()) {
            System.out.println("No subjects available.");
            return;
        }

        for (Subject s : subjects) {
            System.out.println(s);
        }
    }

    // Remove Subject by Name
    public void removeSubject(String name) {
        boolean removed = false;
        for (int i = 0; i < subjects.size(); i++) {
            String subjectName = subjects.get(i).getName();

            if (subjectName.trim().equalsIgnoreCase(name.trim())) {
                subjects.remove(i);
                removed = true;

                System.out.println("Subject removed successfully!");
                break;
            }
        }

        if (!removed) {
            System.out.println("Subject not found.");
        }

    }

    // Update Study Hours
    public void updateStudyHours(String name, int newHours) {

        for (Subject s : subjects) {
            if (s.getName().equalsIgnoreCase(name)) {
                s.setStudyHours(newHours);
                System.out.println("Study hours updated!");
                return;
            }
        }

        System.out.println("Subject not found.");
    }

    public void suggestStudySubject() {

        if (subjects.isEmpty()) {
            System.out.println("No subjects available.");
            return;
        }

        Subject highest = subjects.get(0);

        for (Subject s : subjects) {
            if (s.getPriority() < highest.getPriority()) {
                highest = s;
            }
        }

        System.out.println("Suggested subject to study now:");
        System.out.println(highest);
    }

    public void searchSubject(String name) {

        boolean found = false;

        for (Subject s : subjects) {
            if (s.getName().equalsIgnoreCase(name)) {
                System.out.println("Subject Found:");
                System.out.println(s);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Subject not found.");
        }
    }

    public void sortByExamDate() {

        subjects.sort((s1, s2) -> s1.getExamDate().compareTo(s2.getExamDate()));

        System.out.println("Subjects sorted by exam date!");
    }

    public void showNextExam() {

        if (subjects.isEmpty()) {
            System.out.println("No subjects available.");
            return;
        }

        Subject next = subjects.get(0);

        for (Subject s : subjects) {
            if (s.getExamDate().isBefore(next.getExamDate())) {
                next = s;
            }
        }

        System.out.println("Next Upcoming Exam:");
        System.out.println(next);
    }

    public void saveSubjectsToFile() {

        try {
            FileWriter writer = new FileWriter("subjects.txt");

            for (Subject s : subjects) {
                writer.write(
                        s.getName() + "," +
                                s.getExamDate() + "," +
                                s.getStudyHours() + "," +
                                s.getPriority() + "\n"
                );
            }

            writer.close();

            System.out.println("Subjects saved successfully!");

        } catch (IOException e) {
            e.printStackTrace();   // 🔥 shows real error if something fails
        }
    }


    public void loadSubjectsFromFile() {

        try {
            BufferedReader reader = new BufferedReader(new FileReader("subjects.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                String name = data[0];
                LocalDate date = LocalDate.parse(data[1]);
                int hours = Integer.parseInt(data[2]);
                int priority = Integer.parseInt(data[3]);

                // You didn't save difficulty → so give default value (e.g., 3)
                Subject s = new Subject(name, date, 3, hours, priority);

                subjects.add(s);
            }
            System.out.println("Subjects loaded successfully!");

        } catch (IOException e) {
            System.out.println("No saved data found.");
        }
    }

    // Calculate Total Study Hours
    public int getTotalStudyHours() {

        int total = 0;

        for (Subject s : subjects) {
            total += s.getStudyHours();
        }

        return total;
    }
}
