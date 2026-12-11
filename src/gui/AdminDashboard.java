package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

public class AdminDashboard extends JPanel {
    private JTextArea infoArea;
    private JButton viewQuestionsBtn;
    private JButton addQuestionBtn;
    private JButton clearQuestionsBtn;
    private JButton clearResultsBtn;
    private JButton logoutBtn;
    private JButton viewResultsBtn;
    private MainWindow mainWindow;

    public AdminDashboard(MainWindow mainWindow) {
        this.mainWindow = mainWindow;

        setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel("Welcome, Admin! Your quiz command center awaits:", JLabel.CENTER);
        header.setFont(new Font("Segoe UI", Font.BOLD, 18));
        add(header, BorderLayout.NORTH);

        infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(infoArea);
        add(scrollPane, BorderLayout.CENTER);

        // Create a panel for buttons on the left
        JPanel leftBtnPanel = new JPanel(new GridLayout(0, 1, 0, 10)); // 0 rows, 1 column, 10px vertical gap
        leftBtnPanel.setBorder(new EmptyBorder(0, 10, 0, 10)); // Add padding on left and right

        viewQuestionsBtn = new JButton("View Questions");
        addQuestionBtn = new JButton("Add Question");
        viewResultsBtn = new JButton("View Results");
        clearQuestionsBtn = new JButton("Clear Questions");
        clearResultsBtn = new JButton("Clear Results");
        logoutBtn = new JButton("Logout");

        leftBtnPanel.add(viewQuestionsBtn);
        leftBtnPanel.add(addQuestionBtn);
        leftBtnPanel.add(viewResultsBtn);
        leftBtnPanel.add(clearQuestionsBtn);
        leftBtnPanel.add(clearResultsBtn);
        leftBtnPanel.add(logoutBtn);

        add(leftBtnPanel, BorderLayout.WEST); // Add the button panel to the left

        // Button actions
        viewQuestionsBtn.addActionListener(e -> showAllQuestions());
        addQuestionBtn.addActionListener(e -> openAddQuestionDialog());
        viewResultsBtn.addActionListener(e -> showAllResults());
        clearQuestionsBtn.addActionListener(e -> clearAllQuestions());
        clearResultsBtn.addActionListener(e -> clearAllResults());
        logoutBtn.addActionListener(e -> logout());

        refreshData();
    }

    public void refreshData() {
        infoArea.setText("Fetching quiz info... no coffee needed!\n\n");
        List<Question> questions = FileHandler.loadQuestions();

        infoArea.append("Number of questions loaded: " + questions.size() + "\n");
        infoArea.append("Tip: Click 'View Questions' to take a peek.\n\n");

        List<String[]> results = FileHandler.loadResults();
        infoArea.append("Student attempts recorded: " + results.size() + "\n");
        infoArea.append("Hint: 'Clear Results' wipes the slate clean if needed.\n");
    }

    private void showAllQuestions() {
        List<Question> questions = FileHandler.loadQuestions();
        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No questions yet! Time to add some brain teasers.");
            return;
        }

        StringBuilder sb = new StringBuilder("Current Quiz Questions:\n\n");
        int count = 1;
        for (Question q : questions) {
            sb.append(count++).append(". ").append(q.getQuestionText()).append("\n");
            char optionChar = 'A';
            for (String opt : q.getOptions()) {
                sb.append("   ").append(optionChar++).append(") ").append(opt).append("\n");
            }
            sb.append("   Correct answer: ").append(q.getCorrectAnswer()).append("\n\n");
        }

        JTextArea textArea = new JTextArea(sb.toString());
        textArea.setEditable(false);
        textArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(textArea);
        scrollPane.setPreferredSize(new Dimension(500, 400));

        JOptionPane.showMessageDialog(this, scrollPane, "Quiz Questions", JOptionPane.INFORMATION_MESSAGE);
    }

    private void openAddQuestionDialog() {
        new AddQuestionDialog(mainWindow);
        refreshData();
    }

    private void clearAllQuestions() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete all questions? This action can't be undone.",
                "Confirm Clear Questions",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            FileHandler.clearAllQuestions();
            refreshData();
            JOptionPane.showMessageDialog(this, "All questions removed. Ready for fresh challenges!");
        }
    }

    private void clearAllResults() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Clear all student results? This will erase all past attempts.",
                "Confirm Clear Results",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            FileHandler.clearAllResults();
            refreshData();
            JOptionPane.showMessageDialog(this, "Student results cleared. New beginnings!");
        }
    }

    private void showAllResults() {
        List<String[]> results = FileHandler.loadResults();
        if (results.isEmpty()) {
            JOptionPane.showMessageDialog(this, "🤷 No student results found yet! Encourage them to take the quiz!");
            return;
        }

        String[] columnNames = {"Student Name", "Score", "Date and Time"};

        Object[][] data = new Object[results.size()][3];
        for (int i = 0; i < results.size(); i++) {
            String[] result = results.get(i);
            data[i][0] = result[0];
            data[i][1] = result[1] + "/" + result[2];
            data[i][2] = result[3];
        }

        DefaultTableModel model = new DefaultTableModel(data, columnNames);
        JTable resultsTable = new JTable(model);
        resultsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        resultsTable.setFillsViewportHeight(true);

        JScrollPane scrollPane = new JScrollPane(resultsTable);
        scrollPane.setPreferredSize(new Dimension(500, 300));

        JLabel funnyHeading = new JLabel("🧠 Scoreboard of Champions! 🏆", JLabel.CENTER);
        funnyHeading.setFont(new Font("Segoe UI", Font.BOLD, 16));

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(funnyHeading, BorderLayout.NORTH);
        contentPanel.add(scrollPane, BorderLayout.CENTER);

        JOptionPane.showMessageDialog(this, contentPanel, "Student Quiz Results", JOptionPane.INFORMATION_MESSAGE);
    }

    private void logout() {
        mainWindow.showMainMenu();
    }
}
