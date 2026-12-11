package gui;

import javax.swing.*;
import java.awt.*;

public class MainMenuPanel extends JPanel {
    private MainWindow mainWindow;

    public MainMenuPanel(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();

        JLabel welcome = new JLabel("🎉 Welcome to QuizApp! Choose your adventure:");
        welcome.setFont(new Font("Arial", Font.BOLD, 18));

        JButton adminBtn = new JButton("Admin Login");
        JButton studentBtn = new JButton("Student Quiz");

        adminBtn.addActionListener(e -> mainWindow.showAdminLogin());
        studentBtn.addActionListener(e -> mainWindow.showStudentEntry());

        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.gridx = 0; gbc.gridy = 0;
        add(welcome, gbc);
        gbc.gridy++;
        add(adminBtn, gbc);
        gbc.gridy++;
        add(studentBtn, gbc);
    }
}
