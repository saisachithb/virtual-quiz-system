package gui;

import java.util.*;
import java.io.*;

public class StudentQuiz {
    public static void startQuiz(String studentName, Scanner sc) {
        List<Question> questions = FileHandler.loadQuestions();

        if (questions.isEmpty()) {
            System.out.println(" No questions available. Please contact the admin.");
            return;
        }

        int score = 0;
        int qNum = 1;

        System.out.println("\n--- Welcome to the Quiz, " + studentName + "! ---");

        for (Question q : questions) {
            System.out.println("\nQuestion " + qNum + ":");
            q.displayQuestion();

            char answer;
            while (true) {
                System.out.print("Your Answer (A/B/C/D): ");
                String input = sc.nextLine().trim().toUpperCase();
                if (input.length() == 1 && input.charAt(0) >= 'A' && input.charAt(0) <= 'D') {
                    answer = input.charAt(0);
                    break;
                } else {
                    System.out.println(" Please enter A, B, C, or D.");
                }
            }

            if (q.isCorrect(answer)) {
                System.out.println(" Correct!");
                score++;
            } else {
                System.out.println(" Wrong! Correct answer: " + q.getCorrectAnswer());
            }

            qNum++;
        }

        System.out.println("\n🎓 Quiz Completed, " + studentName + "!");
        System.out.println(" Final Score: " + score + "/" + questions.size());

        saveResult(studentName, score, questions.size());
    }

    private static void saveResult(String studentName, int score, int totalQuestions) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("results.txt", true));
            writer.write(studentName + "," + score + "/" + totalQuestions);
            writer.newLine();
            writer.close();
        } catch (IOException e) {
            System.out.println(" Error saving result: " + e.getMessage());
        }
    }
}
