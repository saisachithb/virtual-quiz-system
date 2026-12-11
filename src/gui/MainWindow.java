package gui;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {
    private CardLayout cardLayout;
    private MainMenuPanel mainMenuPanel;
    private AdminLoginPanel adminLoginPanel;
    private StudentEntryPanel studentEntryPanel;
    private QuizPanel quizPanel;
    private AdminDashboard adminDashboard;

    public MainWindow() {
        setTitle("QuizApp");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        setLayout(cardLayout);

        mainMenuPanel = new MainMenuPanel(this);
        adminLoginPanel = new AdminLoginPanel(this);
        studentEntryPanel = new StudentEntryPanel(this);
        quizPanel = new QuizPanel(this);
        adminDashboard = new AdminDashboard(this);

        add(mainMenuPanel, "MainMenu");
        add(adminLoginPanel, "AdminLogin");
        add(studentEntryPanel, "StudentEntry");
        add(quizPanel, "QuizPanel");
        add(adminDashboard, "AdminDashboard");

        showMainMenu();
    }

    public void showMainMenu() {
        cardLayout.show(getContentPane(), "MainMenu");
    }

    public void showAdminLogin() {
        cardLayout.show(getContentPane(), "AdminLogin");
        // Clear the username and password fields when showing the login panel
        for (Component component : adminLoginPanel.getComponents()) {
            if (component instanceof JPanel) {
                for (Component subComponent : ((JPanel) component).getComponents()) {
                    if (subComponent instanceof JTextField) {
                        ((JTextField) subComponent).setText("");
                    } else if (subComponent instanceof JPasswordField) {
                        ((JPasswordField) subComponent).setText("");
                    }
                }
            }
        }
    }

    public void showStudentEntry() {
        cardLayout.show(getContentPane(), "StudentEntry");
    }
public void showQuizPanel(String studentName) {
    quizPanel.setStudentName(studentName);
    quizPanel.loadQuestions(FileHandler.loadQuestions());
    cardLayout.show(getContentPane(), "QuizPanel");
}

    public void showAdminDashboard() {
        adminDashboard.refreshData();
        cardLayout.show(getContentPane(), "AdminDashboard");
    }
}
