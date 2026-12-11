package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.EmptyBorder;

public class QuizPanel extends JPanel {
    private MainWindow mainWindow;
    private String studentName;
    private java.util.List<Question> questions;
    private int currentIndex = 0;
    private int score = 0;

    private JLabel questionLabel;
    private JRadioButton[] optionButtons;
    private ButtonGroup optionGroup;
    private JButton nextButton;
    private JButton backButton;

    public QuizPanel(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new GridBagLayout()); // Use GridBagLayout to center content
        setBorder(new EmptyBorder(40, 40, 40, 40)); // Keep some padding around the edges

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.insets = new Insets(0, 0, 20, 0); // Add space below the question
        gbc.anchor = GridBagConstraints.CENTER; // Center the question label

        questionLabel = new JLabel("Press Start to begin your brain workout!", JLabel.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 20)); // Increased font size
        add(questionLabel, gbc);

        gbc.gridy = 1;
        gbc.insets = new Insets(0, 0, 20, 0); // Add space below options panel
        gbc.anchor = GridBagConstraints.CENTER; // Center the options panel block
        
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 5, 5)); // Reduced gaps between options
        optionButtons = new JRadioButton[4];
        optionGroup = new ButtonGroup();
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 18)); // Increased font size for options
            optionButtons[i].setHorizontalAlignment(SwingConstants.LEFT); // Align text to the left
            optionButtons[i].setVerticalAlignment(SwingConstants.CENTER); // Center text vertically
            optionGroup.add(optionButtons[i]);
            optionsPanel.add(optionButtons[i]);
        }
        add(optionsPanel, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 0, 0, 0); // No space below the button
        gbc.anchor = GridBagConstraints.CENTER; // Center the button panel
        
        nextButton = new JButton("Start Quiz");
        nextButton.setFont(new Font("Arial", Font.BOLD, 20)); // Increased font size for button
        backButton = new JButton("Back");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // Panel to center the buttons
        buttonPanel.add(backButton);
        buttonPanel.add(nextButton);
        add(buttonPanel, gbc);

        nextButton.addActionListener(e -> handleNext());
        backButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Leave this quiz and return to the main menu?",
                    "Exit Quiz", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                mainWindow.showMainMenu();
            }
        });
    }

    public void setStudentName(String name) {
        this.studentName = name;
    }

    public void loadQuestions(java.util.List<Question> questions) {
        this.questions = questions;
        currentIndex = 0;
        score = 0;
        showQuestion();
    }

    private void showQuestion() {
        if (questions == null || questions.isEmpty()) {
            questionLabel.setText("No questions available. Please ask the admin to add questions.");
            for (JRadioButton button : optionButtons) {
                button.setText("");
                button.setEnabled(false);
            }
            nextButton.setText("Main Menu");
            nextButton.setEnabled(true);
            return;
        }

        for (JRadioButton button : optionButtons) {
            button.setEnabled(true);
        }

        if (currentIndex < questions.size()) {
            Question q = questions.get(currentIndex);
            questionLabel.setText("Q" + (currentIndex + 1) + ": " + q.getQuestionText());
            String[] options = q.getOptions();
            for (int i = 0; i < 4; i++) {
                optionButtons[i].setText(options[i]);
            }
            optionGroup.clearSelection();
            nextButton.setText(currentIndex == questions.size() - 1 ? "Finish" : "Next");
        } else {
            endQuiz();
        }
    }

    private void handleNext() {
        if (questions == null || questions.isEmpty()) {
            mainWindow.showMainMenu();
            return;
        }

        int selected = -1;
        for (int i = 0; i < 4; i++) {
            if (optionButtons[i].isSelected()) {
                selected = i;
                break;
            }
        }

        if (selected == -1) {
            JOptionPane.showMessageDialog(this, "😅 Pick an option, brave quizzer!");
            return;
        }

        Question q = questions.get(currentIndex);
        if (selected == (q.getCorrectAnswer() - 'A')) {
            score++;
        }

        currentIndex++;
        showQuestion();
    }

    private void endQuiz() {
        JOptionPane.showMessageDialog(this, "🎉 " + studentName + ", you scored " + score + "/" + questions.size());
        FileHandler.saveStudentResult(studentName, score, questions.size());
        mainWindow.showMainMenu();
    }
}
