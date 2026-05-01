import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudyPlanner planner = new StudyPlanner();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== STUDY PLANNER MENU ===");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Remove Subject");
            System.out.println("4. Update Study Hours");
            System.out.println("5. Show Total Study Hours");
            System.out.println("6. Sort Subjects by Exam Date");
            System.out.println("7.Show Next Exam");
            System.out.println("8. Suggest What to Study");
            System.out.println("9. Search Subject");
            System.out.println("10. Save Subjects");
            System.out.println("11.Load from file");
            System.out.println("12. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1: // Add Subject
                    System.out.print("Enter Subject Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Exam Year (YYYY): ");
                    int year = sc.nextInt();
                    System.out.print("Enter Exam Month (1-12): ");
                    int month = sc.nextInt();
                    System.out.print("Enter Exam Day (1-31): ");
                    int day = sc.nextInt();
                    LocalDate examDate = LocalDate.of(year, month, day);
                    System.out.print("Enter Difficulty (1-5): ");
                    int difficulty = sc.nextInt();
                    System.out.print("Enter Study Hours: ");
                    int hours = sc.nextInt();
                    System.out.print("Enter Priority (1-highest): ");
                    int priority = sc.nextInt();
                    sc.nextLine(); // consume newline

                    Subject newSub = new Subject(name, examDate, difficulty, hours, priority);
                    planner.addSubject(newSub);
                    System.out.println("Successfully updated");
                    break;

                case 2:
                    System.out.println("\n--- All Subjects ---");
                    planner.displaySubjects();
                    break;

                case 3:
                    System.out.print("Enter Subject Name to Remove: ");
                    String removeName = sc.nextLine().trim();
                    planner.removeSubject(removeName);
                    break;

                case 4:
                    System.out.print("Enter Subject Name to Update: ");
                    String updateName = sc.nextLine();
                    System.out.print("Enter New Study Hours: ");
                    int newHours = sc.nextInt();
                    sc.nextLine(); // consume newline
                    planner.updateStudyHours(updateName, newHours);
                    break;

                case 5:
                    int totalHours = planner.getTotalStudyHours();
                    System.out.println("Total Study Hours: " + totalHours);
                    break;

                case 6:
                    planner.sortByExamDate();
                    break;

                case 7:
                    planner.showNextExam();
                    break;

                case 8:
                    planner.suggestStudySubject();
                    break;

                case 9:
                    System.out.print("Enter subject name to search: ");
                    String searchName = sc.nextLine();
                    planner.searchSubject(searchName);
                    break;

                case 10:
                    planner.saveSubjectsToFile();
                    break;

                case 11:
                     planner.loadSubjectsFromFile();
                     break;

                case 12:
                    System.out.println("Exiting Study Planner. Bye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }

        } while (choice != 12);

        sc.close();
    }
}

