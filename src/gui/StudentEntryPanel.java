package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.border.EmptyBorder;

public class StudentEntryPanel extends JPanel {
    public StudentEntryPanel(MainWindow mainWindow) {
        setLayout(new GridBagLayout()); // Use GridBagLayout to center content
        setBorder(new EmptyBorder(40, 40, 40, 40)); // Keep some padding

        // Create a panel to hold the content that will be centered
        JPanel contentWrapperPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbcWrapper = new GridBagConstraints();
        gbcWrapper.gridx = 0;
        gbcWrapper.insets = new Insets(10, 0, 10, 0); // Vertical spacing between components
        gbcWrapper.anchor = GridBagConstraints.CENTER;

        JLabel welcomeLabel = new JLabel("👋 Hey there, future quiz champ! Enter your Roll Number:", JLabel.CENTER); // Center the label text
        welcomeLabel.setFont(new Font("Comic Sans MS", Font.BOLD, 16));

        JTextField rollNumberField = new JTextField(15); // Set a reasonable preferred column width
        rollNumberField.setFont(new Font("Arial", Font.PLAIN, 14));

        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER)); // Center the input field within its panel
        inputPanel.add(rollNumberField);

        JButton startBtn = new JButton("🚀 Start Quiz");
        JButton backBtn = new JButton("⬅️ Back");

        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        actionPanel.add(backBtn);
        actionPanel.add(startBtn);

        // Add components to the content wrapper panel
        gbcWrapper.gridy = 0;
        contentWrapperPanel.add(welcomeLabel, gbcWrapper);

        gbcWrapper.gridy = 1;
        contentWrapperPanel.add(inputPanel, gbcWrapper);

        gbcWrapper.gridy = 2;
        contentWrapperPanel.add(actionPanel, gbcWrapper);

        // Add the content wrapper panel to the main panel (centered by GridBagLayout)
        GridBagConstraints gbcMain = new GridBagConstraints();
        gbcMain.anchor = GridBagConstraints.CENTER; // Center the wrapper panel
        add(contentWrapperPanel, gbcMain);

        backBtn.addActionListener(e -> mainWindow.showMainMenu());

        startBtn.addActionListener(e -> {
            String rollNumber = rollNumberField.getText().trim();
            if (rollNumber.isEmpty()) {
                JOptionPane.showMessageDialog(this, "😅 Oops! You forgot to enter your Roll Number!");
                return;
            }
            // Clear input and launch quiz panel
            rollNumberField.setText("");
            mainWindow.showQuizPanel(rollNumber);
        });
    }
}
