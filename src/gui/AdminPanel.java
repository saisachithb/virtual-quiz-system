package gui;

import java.util.*;
import java.io.*;

public class AdminPanel {
    private static final String ADMIN_USERNAME = "admin";
    private static final String ADMIN_PASSWORD = "admin123";

    public static void adminMenu(Scanner sc) {
        System.out.print("Enter Admin Username: ");
        String username = sc.nextLine();
        System.out.print("Enter Admin Password: ");
        String password = sc.nextLine();

        if (!username.equals(ADMIN_USERNAME) || !password.equals(ADMIN_PASSWORD)) {
            System.out.println(" Invalid credentials!");
            return;
        }

        int choice;
        do {
            System.out.println("\n--- Admin Panel ---");
            System.out.println("1. Add Question");
            System.out.println("2. View All Questions");
            System.out.println("3. Clear All Questions");
            System.out.println("4. Back to Main Menu");
            System.out.println("5. View Student Stats");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addQuestion(sc);
                    break;
                case 2:
                    viewAllQuestions();
                    break;
                case 3:
                    FileHandler.clearAllQuestions();
                    break;
                case 4:
                    System.out.println(" Returning to main menu...");
                    break;
                case 5:
                    viewStudentStats();
                    break;
                default:
                    System.out.println(" Invalid choice!");
            }
        } while (choice != 4);
    }

    private static void addQuestion(Scanner sc) {
        System.out.print("Enter question: ");
        String questionText = sc.nextLine();

        String[] options = new String[4];
        char[] labels = {'A', 'B', 'C', 'D'};

        for (int i = 0; i < 4; i++) {
            System.out.print("Option " + labels[i] + ": ");
            options[i] = sc.nextLine();
        }

        char correct;
        while (true) {
            System.out.print("Correct option (A/B/C/D): ");
            correct = Character.toUpperCase(sc.nextLine().charAt(0));
            if (correct >= 'A' && correct <= 'D') break;
            System.out.println(" Invalid option. Enter A/B/C/D.");
        }

        Question q = new Question(questionText, options, correct);
        FileHandler.saveQuestion(q);
        System.out.println(" Question added successfully!");
    }

    private static void viewAllQuestions() {
        List<Question> questions = FileHandler.loadQuestions();
        if (questions.isEmpty()) {
            System.out.println(" No questions found.");
            return;
        }

        int count = 1;
        for (Question q : questions) {
            System.out.println("\nQuestion " + count + ":");
            q.displayQuestion();
            System.out.println("Correct Answer: " + q.getCorrectAnswer());
            count++;
        }
    }

    private static void viewStudentStats() {
        File file = new File("results.txt");
        if (!file.exists()) {
            System.out.println(" No student results found.");
            return;
        }

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            System.out.println("\n--- Student Quiz Stats ---");
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    System.out.println(" " + parts[0] + " | Score: " + parts[1]);
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println(" Error reading stats: " + e.getMessage());
        }
    }
}
