package gui;

import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileHandler {
    private static final String QUESTIONS_FILE = "questions.txt";
    private static final String RESULTS_FILE = "results.txt";

    // Save a question to file (append mode)
    public static void saveQuestion(Question q) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(QUESTIONS_FILE, true))) {
            writer.write(q.getQuestionText());
            writer.newLine();
            for (String opt : q.getOptions()) {
                writer.write(opt);
                writer.newLine();
            }
            writer.write(String.valueOf(q.getCorrectAnswer()));
            writer.newLine();
        } catch (IOException e) {
            System.out.println(" Error saving question: " + e.getMessage());
        }
    }

    // Load all questions from file
    public static List<Question> loadQuestions() {
        List<Question> questions = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(QUESTIONS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String questionText = line.trim();
                String[] options = new String[4];
                boolean complete = true;
                for (int i = 0; i < 4; i++) {
                    String option = reader.readLine();
                    if (option == null) {
                        complete = false;
                        break;
                    }
                    options[i] = option.trim();
                }

                String correctLine = complete ? reader.readLine() : null;
                if (!complete || correctLine == null || correctLine.trim().length() != 1) {
                    break;
                }

                char correct = Character.toUpperCase(correctLine.trim().charAt(0));
                if (correct < 'A' || correct > 'D') {
                    break;
                }

                questions.add(new Question(questionText, options, correct));
            }
        } catch (IOException e) {
            System.out.println(" Error loading questions: " + e.getMessage());
        }
        return questions;
    }

    // Clear all questions from file
    public static void clearAllQuestions() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(QUESTIONS_FILE, false))) {
            System.out.println(" All questions cleared!");
        } catch (IOException e) {
            System.out.println(" Error clearing questions: " + e.getMessage());
        }
    }

    // --- STUDENT RESULTS HANDLING ---

    // Load all student results from results.txt
    // Returns a List of String arrays, where each array is [studentName, score, totalQuestions, timestamp]
    public static List<String[]> loadResults() {
        List<String[]> results = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(RESULTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(","); // Split by comma
                if (parts.length == 4) { // Ensure the line has all parts (name, score, total, timestamp)
                    results.add(parts);
                }
            }
        } catch (IOException e) {
            // File might not exist yet; ignore silently
        }
        return results;
    }

    // Save a student's quiz result to results.txt
    public static void saveStudentResult(String studentName, int score, int totalQuestions) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = now.format(formatter);

        String resultLine = studentName + "," + score + "," + totalQuestions + "," + timestamp;
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RESULTS_FILE, true))) {
            bw.write(resultLine);
            bw.newLine();
        } catch (IOException e) {
            System.out.println(" Error saving student result: " + e.getMessage());
        }
    }

    // Clear all student results from results.txt
    public static void clearAllResults() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(RESULTS_FILE, false))) {
            System.out.println(" All student results cleared!");
        } catch (IOException e) {
            System.out.println(" Error clearing student results: " + e.getMessage());
        }
    }
}
